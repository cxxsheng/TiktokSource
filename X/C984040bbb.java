package X;

import android.app.Application;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.BubbleButton;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.0bbb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984040bbb implements C05CK {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final InterfaceC973680bKt LIZ;
    public InterfaceC984090bbg LIZIZ;
    public PopupWindow LIZJ;
    public InterfaceC983990bbW LIZLLL;
    public ElementGuideBubbleStruct LJ;
    public boolean LJFF;
    public final C978470bSc LJI;
    public final NearbyC2BaseFragment LJII;
    public final RunnableC984060bbd LJIIIIZZ;

    @Override // X.C05CK
    public final void LIZ(ElementGuideBubbleStruct bubble) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        LJ(bubble, false);
    }

    @Override // X.C05CK
    public final void LIZJ(ElementGuideBubbleStruct bubble) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        LJ(bubble, true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConfigurationChanged(C1000820c2f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1000490c28.LIZJ()) {
            LIZLLL("configuration_changed");
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0bbd] */
    public C984040bbb(InterfaceC973680bKt pageContext) {
        NearbyC2BaseFragment nearbyC2BaseFragment;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.LIZ = pageContext;
        this.LJI = new C978470bSc("groupon_top_tool_bubble", NearbyBaseMonitorType.REPORT_TEA);
        C1B2O fragment = pageContext.getFragment();
        if (fragment instanceof NearbyC2BaseFragment) {
            nearbyC2BaseFragment = (NearbyC2BaseFragment) fragment;
        } else {
            nearbyC2BaseFragment = null;
        }
        this.LJII = nearbyC2BaseFragment;
        this.LJIIIIZZ = new Runnable() { // from class: X.0bbd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PopupWindow popupWindow = this.a.LIZJ;
                if (popupWindow != null && popupWindow.isShowing()) {
                    C984040bbb c984040bbb = this.a;
                    ElementGuideBubbleStruct elementGuideBubbleStruct = c984040bbb.LJ;
                    if (elementGuideBubbleStruct != null) {
                        C983970bbU.LJ(c984040bbb.LIZ.getPageType(), c984040bbb.LJI, elementGuideBubbleStruct, "auto_dismiss");
                    }
                    this.a.LIZLLL("auto");
                }
            }
        };
    }

    @Override // X.C05CK
    public final void LIZIZ(ElementGuideBubbleStruct bubble) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        InterfaceC983990bbW interfaceC983990bbW = this.LIZLLL;
        if (interfaceC983990bbW != null) {
            interfaceC983990bbW.LIZIZ(bubble);
        }
        LJI(bubble, ImpressionData.Type.CLOSE);
        C983970bbU.LIZIZ(this.LIZ.getPageType(), bubble, "close");
        C983970bbU.LJ(this.LIZ.getPageType(), this.LJI, bubble, "close");
        LIZLLL("close");
    }

    public final void LIZLLL(String reason) {
        Object objCreateFailure;
        View view;
        Intrinsics.checkNotNullParameter(reason, "reason");
        PopupWindow popupWindow = this.LIZJ;
        if (popupWindow != null && popupWindow.isShowing()) {
            InterfaceC984090bbg interfaceC984090bbg = this.LIZIZ;
            if (interfaceC984090bbg != null && (view = interfaceC984090bbg.getView()) != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, this.LJIIIIZZ);
            }
            ElementGuideBubbleStruct elementGuideBubbleStruct = this.LJ;
            if (elementGuideBubbleStruct != null) {
                C983970bbU.LIZJ(this.LIZ.getPageType(), elementGuideBubbleStruct, reason);
            }
            try {
                PopupWindow popupWindow2 = this.LIZJ;
                if (popupWindow2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.com.bub.ele2", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.log(6, "TopToolEntranceManager", thM1869exceptionOrNullimpl.toString());
            }
            C1009660cGv.LIZJ(this);
        }
    }

    public final void LJI(ElementGuideBubbleStruct elementGuideBubbleStruct, ImpressionData.Type type) {
        Boolean boolValueOf;
        String objectType;
        String objectSvrData;
        List<String> actions;
        FrequencyInfo frequencyData = elementGuideBubbleStruct.getFrequencyData();
        String objectIndex = null;
        if (frequencyData != null && (actions = frequencyData.getActions()) != null) {
            String lowerCase = type.name().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolValueOf = Boolean.valueOf(actions.contains(lowerCase));
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false)) {
            FrequencyInfo frequencyData2 = elementGuideBubbleStruct.getFrequencyData();
            if (frequencyData2 != null) {
                objectType = frequencyData2.getObjectType();
            } else {
                objectType = null;
            }
            String strLJFF = C547560LSt.LJFF(objectType);
            if (frequencyData2 != null) {
                objectIndex = frequencyData2.getObjectIndex();
            }
            String str = "";
            if (objectIndex == null) {
                objectIndex = "";
            }
            if (frequencyData2 != null && (objectSvrData = frequencyData2.getObjectSvrData()) != null) {
                str = objectSvrData;
            }
            C984160bbn c984160bbnLIZ = C984150bbm.LIZ(new ImpressionData(type, strLJFF, objectIndex, str), 7);
            MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            msgUploadManager.LIZIZ(application, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c984160bbnLIZ.LIZ));
        }
    }

    public final void LJ(ElementGuideBubbleStruct elementGuideBubbleStruct, boolean z) {
        String jumpUrl;
        Object obj;
        InterfaceC981300bXB interfaceC981300bXB;
        InterfaceC983990bbW interfaceC983990bbW;
        BubbleButton button;
        JsonObject jsonObject = null;
        if (!z || (button = elementGuideBubbleStruct.getButton()) == null || (jumpUrl = button.getJumpUrl()) == null || jumpUrl.length() == 0) {
            jumpUrl = elementGuideBubbleStruct.getJumpUrl();
        }
        HashMap map = new HashMap();
        Map<String, Object> trackParams = elementGuideBubbleStruct.getTrackParams();
        if (trackParams == null || (obj = trackParams.get("entrance_name")) == null) {
            obj = "unknown";
        }
        map.put("life_groupon_entrance_name", obj);
        String strLJ = C1008860cFd.LJ(this.LIZ.getFragment(), "c47327.d246158", map, null, false, 28);
        if (strLJ != null) {
            jsonObject = new JsonObject();
            C978920bTL.LIZLLL(jsonObject, strLJ);
        }
        if (jumpUrl != null && C1009520cGh.LIZ(jumpUrl)) {
            C978910bTK.LIZLLL(jumpUrl, this.LIZ.getPageType(), elementGuideBubbleStruct.getTarget(), jsonObject);
        }
        InterfaceC983990bbW interfaceC983990bbW2 = this.LIZLLL;
        if (interfaceC983990bbW2 != null) {
            interfaceC983990bbW2.LIZIZ(elementGuideBubbleStruct);
        }
        LJI(elementGuideBubbleStruct, ImpressionData.Type.CLICK);
        C983970bbU.LIZIZ(this.LIZ.getPageType(), elementGuideBubbleStruct, "click");
        C983970bbU.LJ(this.LIZ.getPageType(), this.LJI, elementGuideBubbleStruct, "click");
        if (2 == elementGuideBubbleStruct.getBubbleCategory() && (interfaceC983990bbW = this.LIZLLL) != null) {
            interfaceC983990bbW.LJ(elementGuideBubbleStruct);
        }
        NearbyC2BaseFragment nearbyC2BaseFragment = this.LJII;
        if (nearbyC2BaseFragment != null && (interfaceC981300bXB = (InterfaceC981300bXB) nearbyC2BaseFragment.nM(InterfaceC981300bXB.class)) != null) {
            interfaceC981300bXB.ND0(true);
        }
        LIZLLL("click");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C984040bbb LJFF(final com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct r9, android.view.View r10, final X.InterfaceC983990bbW r11, int r12) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C984040bbb.LJFF(com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct, android.view.View, X.0bbW, int):X.0bbb");
    }
}
