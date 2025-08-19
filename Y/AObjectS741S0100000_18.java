package Y;

import X.C0TH7;
import X.C746760TAx;
import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.ImShareContactStruct;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishImShareSettingItem;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AObjectS741S0100000_18 implements Function2 {
    public final int $t;
    public Object l0;

    public static final Object invoke$0(AObjectS741S0100000_18 aObjectS741S0100000_18, Object obj, Object obj2) {
        return ((VideoPublishEditModel) aObjectS741S0100000_18.l0).getLiveWaterMarkRect((Context) obj, (int[]) obj2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS741S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$2(AObjectS741S0100000_18 aObjectS741S0100000_18, Object obj, Object obj2) {
        ((EventMapBuilder) aObjectS741S0100000_18.l0).appendParam((String) obj, (String) obj2);
        return null;
    }

    public static final Object invoke$3(AObjectS741S0100000_18 aObjectS741S0100000_18, Object obj, Object obj2) {
        C746760TAx c746760TAx;
        PublicationExamineController.LJIIL(((C0TH7) aObjectS741S0100000_18.l0).F);
        if (!((Boolean) obj).booleanValue() && ((C0TH7) aObjectS741S0100000_18.l0).getActivity() != null && !((C0TH7) aObjectS741S0100000_18.l0).getActivity().isFinishing() && (c746760TAx = ((C0TH7) aObjectS741S0100000_18.l0).C1) != null) {
            c746760TAx.LJ();
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS741S0100000_18 aObjectS741S0100000_18, Object obj, Object obj2) {
        ImShareContactStruct contact = (ImShareContactStruct) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(contact, "contact");
        if (zBooleanValue) {
            ((PublishImShareSettingItem) aObjectS741S0100000_18.l0).m973getSelectedContactList().add(contact);
            AFLambdaS375S0000000_18 extendMob = AFLambdaS375S0000000_18.get$arr$(94);
            Intrinsics.checkNotNullParameter(extendMob, "extendMob");
            CreativeMonitorExperiment.LJII("share_video", new ALambdaS491S0200000_18(contact, (ImShareContactStruct) extendMob, (Function1<? super EventMapBuilder, Unit>) 54));
        } else {
            ((PublishImShareSettingItem) aObjectS741S0100000_18.l0).m973getSelectedContactList().remove(contact);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS741S0100000_18 aObjectS741S0100000_18, Object obj, Object obj2) {
        IExternalService iExternalService = (IExternalService) obj;
        try {
            VideoPublishConfig.Builder builder = new VideoPublishConfig.Builder("");
            builder.shootWay("reedit");
            builder.enterFrom("link");
            VideoPublishConfig videoPublishConfigBuild = builder.build();
            Activity previousActivity = ActivityStack.getPreviousActivity();
            if (previousActivity != null && !previousActivity.isFinishing() && !previousActivity.isDestroyed()) {
                iExternalService.publishService().startEditAwemePublishPage(previousActivity, videoPublishConfigBuild, (Aweme) aObjectS741S0100000_18.l0);
                return null;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.par3.PublishVideoJumpActivity$15", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
