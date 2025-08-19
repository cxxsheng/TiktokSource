package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLE_GET_FRAME_FLAGS;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.nlecomponent.component.FrameSizeOption;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Tp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762680Tp9 {
    public final INLEMediaSession LIZ;

    public C762680Tp9(INLEMediaSession nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LIZ = nleSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(final C762680Tp9 c762680Tp9, Context context, ArrayList t2, int i, int i2, NLE_GET_FRAME_FLAGS flag, boolean z, ArrayList arrayList, List list, List list2, int i3) throws InterruptedException {
        Pair pair;
        final List list3 = list;
        final ArrayList arrayList2 = arrayList;
        final boolean z2 = z;
        final Context context2 = context;
        final List list4 = null;
        if ((i3 & 1) != 0) {
            context2 = null;
        }
        if ((i3 & 32) != 0) {
            z2 = false;
        }
        if ((i3 & 64) != 0) {
            arrayList2 = null;
        }
        if ((i3 & 128) != 0) {
            list3 = null;
        }
        if ((i3 & 256) == 0) {
            list4 = list2;
        }
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(flag, "flag");
        FrameSizeOption frameSizeOption = FrameSizeOption.DEFAULT;
        if (i == frameSizeOption.getValue() && i2 == frameSizeOption.getValue()) {
            if (i > 0 && i2 > 0) {
                pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
            } else {
                Pair<Integer, Integer> canvasSize = c762680Tp9.LIZ.LJI().getCanvasSize();
                Integer first = canvasSize.getFirst();
                Integer second = canvasSize.getSecond();
                float fIntValue = first.intValue();
                Intrinsics.checkNotNull(second);
                float fIntValue2 = fIntValue / second.intValue();
                if (first.intValue() > second.intValue()) {
                    pair = new Pair(Integer.valueOf((int) (fIntValue2 * 256)), 256);
                } else {
                    pair = new Pair(256, Integer.valueOf((int) (256 / fIntValue2)));
                }
            }
        } else {
            pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        final CountDownLatch countDownLatch = new CountDownLatch(t2.size());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        c762680Tp9.LIZ.LJI().LJJLI(t2, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), flag, z2, new INLEListenerGetImage() { // from class: X.0Gkp
            /* JADX WARN: Type inference failed for: r0v24, types: [T, android.graphics.Bitmap] */
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerGetImage
            public final int LIZ(byte[] bArr, int i4, int i5, int i6, float f) {
                ArrayList<Long> arrayList3;
                String absolutePath;
                if (bArr != null) {
                    if (list3 != null && context2 != null) {
                        Ref.ObjectRef<Bitmap> objectRef2 = objectRef;
                        if (objectRef2.element == null) {
                            objectRef2.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                        }
                        Bitmap bitmap = objectRef.element;
                        if (bitmap != null) {
                            Ref.IntRef intRef2 = intRef;
                            C762680Tp9 c762680Tp92 = c762680Tp9;
                            Context context3 = context2;
                            List<String> list5 = list3;
                            bitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                            String strValueOf = String.valueOf(intRef2.element);
                            if (intRef2.element < 10) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('0');
                                sb.append(strValueOf);
                                strValueOf = StringBuilderCache.release(sb);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strValueOf);
                            sb2.append(".png");
                            String strRelease = StringBuilderCache.release(sb2);
                            c762680Tp92.getClass();
                            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context3, null);
                            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath()) != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(absolutePath);
                                sb3.append('/');
                                sb3.append(strRelease);
                                String strRelease2 = StringBuilderCache.release(sb3);
                                if (C428710Gkk.LIZ(Bitmap.CompressFormat.PNG, bitmap, new File(strRelease2)) && strRelease2 != null) {
                                    list5.add(strRelease2);
                                }
                            }
                        }
                        intRef.element++;
                    }
                    List<Float> list6 = list4;
                    if (list6 != null) {
                        list6.add(Float.valueOf(f));
                    }
                    if (z2 && (arrayList3 = arrayList2) != null) {
                        arrayList3.add(Long.valueOf(i4 * 1000));
                    }
                }
                countDownLatch.countDown();
                return 0;
            }
        });
        countDownLatch.await();
        Bitmap bitmap = (Bitmap) objectRef.element;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }
}
