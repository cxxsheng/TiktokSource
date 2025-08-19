package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxThreads;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxViewClient;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12c6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19833512c6 extends LynxViewClient {
    public InterfaceC19832112bs a;
    public InterfaceC19833312c4 b;
    public final C19833012c1 c = new C19833012c1(0);
    public String d = "not_set";
    public String e = "not_set";

    @Override // com.lynx.tasm.LynxViewClient
    public final void onDataUpdated() {
        super.onPageUpdate();
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        interfaceC19833312c4.onDataUpdated();
        C19836212cX.LIZ("BDLynxViewClient", "onDataUpdated");
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstScreen() {
        super.onFirstScreen();
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        interfaceC19833312c4.onFirstScreen();
        C19836212cX.LIZJ("BDLynxViewClient", "onFirstScreen");
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLoadSuccess() {
        super.onLoadSuccess();
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        interfaceC19833312c4.onLoadSuccess();
        C19836212cX.LIZJ("BDLynxViewClient", "onLoadSuccess");
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPageUpdate() {
        super.onPageUpdate();
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        interfaceC19833312c4.onPageUpdate();
        C19836212cX.LIZ("BDLynxViewClient", "onPageUpdate");
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onRuntimeReady() {
        super.onRuntimeReady();
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        interfaceC19833312c4.onRuntimeReady();
        C19836212cX.LIZJ("BDLynxViewClient", "onRuntimeReady");
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedError(String str) {
        super.onReceivedError(str);
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    public final String shouldRedirectImageUrl(String str) {
        InterfaceC19832112bs interfaceC19832112bs = this.a;
        if (interfaceC19832112bs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageUrlReWriter");
            interfaceC19832112bs = null;
        }
        return interfaceC19832112bs.LIZ(this.c, str);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) {
        super.onFirstLoadPerfReady(lynxPerfMetric);
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        JSONObject jSONObject = null;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        if (lynxPerfMetric != null) {
            jSONObject = lynxPerfMetric.toJSONObject();
        }
        interfaceC19833312c4.onFirstLoadPerfReady(jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstLoadPerfReady: metric=");
        sb.append(lynxPerfMetric);
        C19836212cX.LIZJ("BDLynxViewClient", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLoadFailed(String str) {
        super.onLoadFailed(str);
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        interfaceC19833312c4.onLoadFail(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFailed: msg=");
        sb.append(str);
        C19836212cX.LIZIZ("BDLynxViewClient", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPageStart(String str) {
        super.onPageStart(str);
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        interfaceC19833312c4.onPageStart(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageStart: url=");
        sb.append(str);
        C19836212cX.LIZJ("BDLynxViewClient", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onUpdatePerfReady(LynxPerfMetric lynxPerfMetric) {
        super.onUpdatePerfReady(lynxPerfMetric);
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        JSONObject jSONObject = null;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        if (lynxPerfMetric != null) {
            jSONObject = lynxPerfMetric.toJSONObject();
        }
        interfaceC19833312c4.LIZJ(jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdatePerfReady: metric=");
        sb.append(lynxPerfMetric);
        C19836212cX.LIZJ("BDLynxViewClient", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedJSError(LynxError lynxError) {
        String msg;
        final String msg2;
        super.onReceivedJSError(lynxError);
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        String msg3 = null;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        if (lynxError != null) {
            msg = lynxError.getMsg();
        } else {
            msg = null;
        }
        interfaceC19833312c4.onReceivedError(msg);
        if (lynxError != null) {
            msg2 = lynxError.getMsg();
        } else {
            msg2 = null;
        }
        final String groupId = this.d;
        final String cardId = this.e;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Lazy lazy = BDLynxThreads.LIZ;
        new Runnable() { // from class: X.12bd
            @Override // java.lang.Runnable
            public final void run() {
                String str = msg2;
                String groupId2 = groupId;
                String cardId2 = cardId;
                Intrinsics.checkNotNullParameter(groupId2, "$groupId");
                Intrinsics.checkNotNullParameter(cardId2, "$cardId");
                try {
                    C19830512bc.LIZ(str, groupId2, cardId2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.bdl1.rep1.bdl3", "rjserr5", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        ((InterfaceC19832212bt) BDLynxThreads.LIZ.getValue()).LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedJSError: info=");
        if (lynxError != null) {
            msg3 = lynxError.getMsg();
        }
        sb.append(msg3);
        C19836212cX.LIZIZ("BDLynxViewClient", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedJavaError(LynxError lynxError) {
        String msg;
        super.onReceivedJavaError(lynxError);
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        String msg2 = null;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        if (lynxError != null) {
            msg = lynxError.getMsg();
        } else {
            msg = null;
        }
        interfaceC19833312c4.onReceivedError(msg);
        InterfaceC19833712c8 interfaceC19833712c8 = (InterfaceC19833712c8) C1299920jp5.LIZ.LIZ(InterfaceC19833712c8.class);
        if (interfaceC19833712c8 != null) {
            interfaceC19833712c8.LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedError: info=");
        if (lynxError != null) {
            msg2 = lynxError.getMsg();
        }
        sb.append(msg2);
        C19836212cX.LIZIZ("BDLynxViewClient", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedNativeError(LynxError lynxError) {
        String msg;
        super.onReceivedError(lynxError);
        InterfaceC19833312c4 interfaceC19833312c4 = this.b;
        String msg2 = null;
        if (interfaceC19833312c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
            interfaceC19833312c4 = null;
        }
        if (lynxError != null) {
            msg = lynxError.getMsg();
        } else {
            msg = null;
        }
        interfaceC19833312c4.onReceivedError(msg);
        InterfaceC19833712c8 interfaceC19833712c8 = (InterfaceC19833712c8) C1299920jp5.LIZ.LIZ(InterfaceC19833712c8.class);
        if (interfaceC19833712c8 != null) {
            interfaceC19833712c8.LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedNativeError: info=");
        if (lynxError != null) {
            msg2 = lynxError.getMsg();
        }
        sb.append(msg2);
        C19836212cX.LIZIZ("BDLynxViewClient", StringBuilderCache.release(sb));
    }
}
