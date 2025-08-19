package Y;

import X.C0LLN;
import X.C2268221DjV;
import X.C540660L2f;
import X.C545510LKw;
import X.C744010T0i;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.util.BooleanAsIntTypeAdapter;
import com.ss.android.ugc.aweme.services.social.GenerateStickerConfig;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.sticker.text.DMTEditStickerMgr;
import com.ss.android.ugc.aweme.sticker.text.DMTEditTextStickerMgr;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class AOSubscribeS68S0400000_12 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Uri> observableEmitter) throws IOException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8 A[Catch: all -> 0x00d4, TryCatch #1 {all -> 0x00d4, blocks: (B:30:0x00c3, B:32:0x00c8, B:33:0x00d0), top: B:39:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$1(Y.AOSubscribeS68S0400000_12 r13, io.reactivex.ObservableEmitter r14) {
        /*
            java.lang.String r0 = "emitter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.Object r10 = r13.l0
            X.0KyO r10 = (X.C539090KyO) r10
            java.lang.Object r7 = r13.l1
            android.content.Context r7 = (android.content.Context) r7
            java.lang.Object r12 = r13.l2
            android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
            java.lang.Object r13 = r13.l3
            android.graphics.Rect r13 = (android.graphics.Rect) r13
            r10.getClass()
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "croim"
            java.lang.String r3 = "c.s.a.u.aw.ds.br.ima.pic.jsb3"
            X.0KyK r2 = new X.0KyK
            com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode r1 = com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode.CROP_RESULT_EXCEPTION
            r0 = 6
            r8 = 0
            r2.<init>(r1, r8, r0)
            int r11 = r13.left     // Catch: java.lang.Throwable -> La9
            int r9 = r13.top     // Catch: java.lang.Throwable -> La9
            int r1 = r13.width()     // Catch: java.lang.Throwable -> La9
            int r0 = r13.height()     // Catch: java.lang.Throwable -> La9
            android.graphics.Bitmap r11 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r12, r11, r9, r1, r0)     // Catch: java.lang.Throwable -> La9
            java.lang.String r0 = "createBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)     // Catch: java.lang.Throwable -> La9
            com.ss.android.ugc.aweme.dsp.bridge.image.picker.SupportFileExtension r0 = r10.c     // Catch: java.lang.Throwable -> La9
            java.lang.String r0 = r0.getExt()     // Catch: java.lang.Throwable -> La9
            X.0KyK r1 = X.C539060KyL.LIZ(r7, r0)     // Catch: java.lang.Throwable -> La9
            T r9 = r1.LIZJ     // Catch: java.lang.Throwable -> La9
            java.io.File r9 = (java.io.File) r9     // Catch: java.lang.Throwable -> La9
            boolean r0 = r1.LIZJ()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto La3
            if (r9 == 0) goto La3
            boolean r0 = r9.exists()     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L5d
            r9.createNewFile()     // Catch: java.lang.Throwable -> La9
        L5d:
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> La9
            r7.<init>(r9)     // Catch: java.lang.Throwable -> La9
            com.ss.android.ugc.aweme.dsp.bridge.image.picker.SupportFileExtension r0 = r10.c     // Catch: java.lang.Throwable -> La0
            android.graphics.Bitmap$CompressFormat r1 = r0.getFormat()     // Catch: java.lang.Throwable -> La0
            r0 = 100
            r11.compress(r1, r0, r7)     // Catch: java.lang.Throwable -> La0
            r7.flush()     // Catch: java.lang.Throwable -> La0
            long r0 = r10.d     // Catch: java.lang.Throwable -> La0
            r12 = 0
            int r11 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r11 <= 0) goto L88
            boolean r0 = r9.exists()     // Catch: java.lang.Throwable -> La0
            if (r0 == 0) goto L95
            long r11 = r9.length()     // Catch: java.lang.Throwable -> La0
            long r0 = r10.d     // Catch: java.lang.Throwable -> La0
            int r10 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r10 > 0) goto L95
        L88:
            com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode r0 = com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode.SUCCESS     // Catch: java.lang.Throwable -> La0
            r2.LIZIZ(r0)     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = r9.getAbsolutePath()     // Catch: java.lang.Throwable -> La0
            r2.LIZJ = r0     // Catch: java.lang.Throwable -> La0
            r9 = r8
            goto L9a
        L95:
            com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode r0 = com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode.FILE_TOO_LARGE     // Catch: java.lang.Throwable -> La0
            r2.LIZIZ(r0)     // Catch: java.lang.Throwable -> La0
        L9a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lad
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lad
            goto Lb8
        La0:
            r0 = move-exception
            r9 = r8
            goto Lae
        La3:
            com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode r0 = r1.LIZ     // Catch: java.lang.Throwable -> La9
            r2.LIZIZ(r0)     // Catch: java.lang.Throwable -> La9
            goto Ldf
        La9:
            r0 = move-exception
            r7 = r8
            r9 = r8
            goto Lae
        Lad:
            r0 = move-exception
        Lae:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        Lb8:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto Lc1
            r2.LIZ(r0)
        Lc1:
            if (r7 == 0) goto Lc6
            r7.close()     // Catch: java.lang.Throwable -> Ld4
        Lc6:
            if (r9 == 0) goto Ld0
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r9)     // Catch: java.lang.Throwable -> Ld4
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> Ld4
        Ld0:
            kotlin.Result.m1866constructorimpl(r8)     // Catch: java.lang.Throwable -> Ld4
            goto Ldf
        Ld4:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        Ldf:
            r14.onNext(r2)
            r14.onComplete()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS68S0400000_12.subscribe$1(Y.AOSubscribeS68S0400000_12, io.reactivex.ObservableEmitter):void");
    }

    public static final void subscribe$2(AOSubscribeS68S0400000_12 aOSubscribeS68S0400000_12, ObservableEmitter textEmitter) {
        Intrinsics.checkNotNullParameter(textEmitter, "textEmitter");
        if (((Activity) aOSubscribeS68S0400000_12.l0).isFinishing()) {
            textEmitter.onError(new Throwable("生成文字贴纸的时候，页面已经销毁"));
            return;
        }
        DMTEditStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZIZ();
        ArrayList arrayList = new ArrayList();
        List list = (List) aOSubscribeS68S0400000_12.l1;
        Intrinsics.checkNotNull(list);
        StoryPublishInfo storyPublishInfo = (StoryPublishInfo) aOSubscribeS68S0400000_12.l2;
        Activity context = (Activity) aOSubscribeS68S0400000_12.l0;
        Ref.IntRef intRef = (Ref.IntRef) aOSubscribeS68S0400000_12.l3;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TextStickerData textStickerDataLIZ = C545510LKw.LIZ((GenerateStickerConfig) it.next(), storyPublishInfo);
            textStickerDataLIZ.setX(textStickerDataLIZ.getX() / storyPublishInfo.getScreenSize().getFirst().floatValue());
            textStickerDataLIZ.setY(textStickerDataLIZ.getY() / storyPublishInfo.getScreenSize().getSecond().floatValue());
            int i = intRef.element + 1;
            intRef.element = i;
            Pair<Integer, Integer> screenSize = storyPublishInfo.getScreenSize();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenSize, "screenSize");
            Bitmap bitmap = (Bitmap) C0LLN.LJII(context, new C744010T0i(context, textStickerDataLIZ), textStickerDataLIZ.getX(), textStickerDataLIZ.getY(), screenSize).getFirst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()));
            String str = File.separator;
            sb.append(str);
            sb.append("effect");
            sb.append(str);
            sb.append("text_stickers");
            sb.append(str);
            sb.append(System.currentTimeMillis());
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(DigestUtils.md5Hex(UUID.randomUUID().toString()));
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append("text_sticker_");
            sb3.append(i);
            sb3.append(".png");
            String strRelease3 = StringBuilderCache.release(sb3);
            C0LLN.LIZIZ(strRelease3);
            C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, bitmap, new File(strRelease3));
            C540660L2f.LJI(bitmap);
            textStickerDataLIZ.setX(textStickerDataLIZ.getX() * screenSize.getFirst().intValue());
            textStickerDataLIZ.setY(textStickerDataLIZ.getY() * screenSize.getSecond().intValue());
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.enableComplexMapKeySerialization();
            gsonBuilder.registerTypeAdapter(Integer.TYPE, new BooleanAsIntTypeAdapter());
            String json = GsonProtectorUtils.toJson(gsonBuilder.create(), textStickerDataLIZ);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("text_sticker_");
            sb4.append(i);
            StickerItemModel stickerItemModel = new StickerItemModel(StringBuilderCache.release(sb4), strRelease3, "", i, false, 0, 10000, 2);
            stickerItemModel.w = 1.0f;
            stickerItemModel.h = 1.0f;
            stickerItemModel.isImageStickerLayer = true;
            stickerItemModel.extra = json;
            arrayList.add(stickerItemModel);
        }
        textEmitter.onNext(arrayList);
        textEmitter.onComplete();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$0(Y.AOSubscribeS68S0400000_12 r15, io.reactivex.ObservableEmitter r16) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS68S0400000_12.subscribe$0(Y.AOSubscribeS68S0400000_12, io.reactivex.ObservableEmitter):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS68S0400000_12(Object obj, Activity activity, List<GenerateStickerConfig> list, StoryPublishInfo storyPublishInfo, Ref.IntRef intRef) {
        this.$t = intRef;
        this.l0 = obj;
        this.l1 = activity;
        this.l2 = list;
        this.l3 = storyPublishInfo;
    }
}
