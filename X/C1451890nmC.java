package X;

import android.graphics.drawable.Drawable;
import android.util.Base64;
import androidx.fragment.app.Fragment;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.live.browser.jsbridge.base.GetPictureResultModel;
import com.bytedance.android.live.room.IMiddlewareLiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.FileInputStream;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451890nmC extends AbstractC287330B7w<C1451900nmD, GetPictureResultModel> implements InterfaceC1480980oX7 {
    public final Fragment a;
    public C0Q7I b;

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onCustomPanelPicked(String str, String str2, String str3) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onError(String str) {
    }

    @Override // X.InterfaceC1480980oX7
    public final void onPicked(String str, String str2, IThemeShowArea iThemeShowArea, C0QAJ c0qaj, int i) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onVipEmojiTemplatePicked(Drawable drawable, String str) {
    }

    @Override // X.InterfaceC1480980oX7
    public final void onCanceled() {
        finishWithFailure(new IllegalStateException("canceled"));
    }

    public C1451890nmC(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // X.InterfaceC1480980oX7
    public final void onCustomEmojiPicked(final String str, int i) {
        try {
            Task.callInBackground(new Callable() { // from class: X.0HGY
                @Override // java.util.concurrent.Callable
                public final Object call() throws Throwable {
                    C1451890nmC c1451890nmC = this.a;
                    String str2 = str;
                    c1451890nmC.getClass();
                    FileInputStream fileInputStream = new FileInputStream(str2);
                    Throwable th = null;
                    try {
                        byte[] bArr = new byte[fileInputStream.available()];
                        fileInputStream.read(bArr);
                        String strEncodeToString = Base64.encodeToString(bArr, 2);
                        CloseableKt.closeFinally(fileInputStream, null);
                        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "use(...)");
                        return strEncodeToString;
                    } catch (Throwable th2) {
                        try {
                            CatcherTrace.reportThrowable(th2, "c.b.a.l.bro1.j.up.get5", "con1tbas2", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th2;
                                CloseableKt.closeFinally(fileInputStream, th);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                }
            }).continueWith(new Continuation() { // from class: X.0wcP
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v0, types: [X.0wcQ] */
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    C1451890nmC c1451890nmC = this.a;
                    GetPictureResultModel getPictureResultModel = new GetPictureResultModel();
                    String str2 = str;
                    ?? r2 = new Object() { // from class: X.0wcQ

                        @SerializedName("localPath")
                        public String LIZ;

                        @SerializedName("base64")
                        public String LIZIZ;

                        public final void LIZ(String str3) {
                            this.LIZIZ = str3;
                        }

                        public final void LIZIZ(String str3) {
                            this.LIZ = str3;
                        }
                    };
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("file://");
                    sb.append(str2);
                    r2.LIZIZ(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("data:image/png;base64,");
                    sb2.append((String) task.getResult());
                    r2.LIZ(StringBuilderCache.release(sb2));
                    getPictureResultModel.LIZ(r2);
                    c1451890nmC.finishWithResult(getPictureResultModel);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.get5", "hpic2", "java/lang/Exception", ProfileManager.VERSION);
            finishWithFailure(e);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        int iIntValue;
        int iIntValue2;
        C1451900nmD params = (C1451900nmD) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Integer numLIZJ = params.LIZJ();
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 1;
            }
            C1149704Uy c1149704Uy = new SSettingKey<Integer>() { // from class: X.04Uy
            };
            Integer value = c1149704Uy.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            int iMax = Math.max(iIntValue, value.intValue());
            Integer numLIZ = params.LIZ();
            if (numLIZ != null) {
                iIntValue2 = numLIZ.intValue();
            } else {
                iIntValue2 = 1;
            }
            C1148804Up c1148804Up = new SSettingKey<Integer>() { // from class: X.04Up
            };
            Integer value2 = c1148804Up.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            int iMax2 = Math.max(iIntValue2, value2.intValue());
            Integer numLIZJ2 = params.LIZJ();
            if (numLIZJ2 == null) {
                numLIZJ2 = c1149704Uy.getValue();
            }
            Intrinsics.checkNotNull(numLIZJ2);
            int iMax3 = Math.max(1, numLIZJ2.intValue());
            Integer numLIZ2 = params.LIZ();
            if (numLIZ2 == null) {
                numLIZ2 = c1148804Up.getValue();
            }
            Intrinsics.checkNotNull(numLIZ2);
            C0Q7I c0q7iCreateImagePicker = ((IMiddlewareLiveSDKService) ServiceManager.LJIIJ(IMiddlewareLiveSDKService.class)).createImagePicker(null, this.a, "pick_custom_gift_picture", iMax3, Math.max(1, numLIZ2.intValue()), iMax, iMax2, this, null, null);
            this.b = c0q7iCreateImagePicker;
            if (c0q7iCreateImagePicker != null) {
                Integer numLIZIZ = params.LIZIZ();
                if (numLIZIZ == null) {
                    numLIZIZ = C1408160mdf.LIZ.getValue();
                }
                Intrinsics.checkNotNull(numLIZIZ);
                ((C1480900oWz) c0q7iCreateImagePicker).LJIIZILJ(numLIZIZ.intValue());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.get5", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            finishWithFailure(e);
        }
    }
}
