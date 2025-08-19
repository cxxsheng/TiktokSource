package Y;

import X.AbstractViewOnClickListenerC2252161Cyh;
import X.C103N;
import X.C103O;
import X.C1064503zE;
import X.C19439810un;
import X.C1D0W;
import X.C1DZA;
import X.C21293318Em;
import X.C2242661CjN;
import X.C2242671CjO;
import X.C2251331CxM;
import X.C2253121D0p;
import X.C2253271D1e;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity;
import com.ss.android.ugc.aweme.shortvideo.PublishDialogFragment;
import com.ss.android.ugc.aweme.shortvideo.PublishDialogFragmentV2;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class AObjectS335S0100000_48 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$11(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        PublishDialogFragment.vV((PublishDialogFragment) aObjectS335S0100000_48.l0, (EventMapBuilder) obj);
        return null;
    }

    public static final Object invoke$14(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        PublishDialogFragment.uV((PublishDialogFragment) aObjectS335S0100000_48.l0, (EventMapBuilder) obj);
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    public AObjectS335S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$16(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        ((C2242671CjO) aObjectS335S0100000_48.l0).onClick((View) obj);
        return null;
    }

    public static final Object invoke$18(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        ((C2242661CjN) aObjectS335S0100000_48.l0).onClick((View) obj);
        return null;
    }

    public AObjectS335S0100000_48(SettingCommonProtocolActivity settingCommonProtocolActivity, int i) {
        this.$t = i;
        switch (i) {
            case 3:
            case 10:
                this.l0 = settingCommonProtocolActivity;
                break;
            default:
                this.l0 = settingCommonProtocolActivity;
                break;
        }
    }

    public static final Object invoke$0(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        C1DZA c1dza = (C1DZA) aObjectS335S0100000_48.l0;
        c1dza.getClass();
        ((IExternalService) ((LoadPluginScope) obj).getService(IExternalService.class)).publishService().setLiveThumCallback(c1dza.LIZJ);
        return null;
    }

    public static final Object invoke$1(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aObjectS335S0100000_48.l0;
        CallScope callScope = (CallScope) obj;
        headerDetailActivity.getClass();
        callScope.on(3, new AObjectS525S0100000_48(headerDetailActivity, 4));
        return callScope.onDefault(new AObjectS525S0100000_48(headerDetailActivity, 5));
    }

    public static final Object invoke$3(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        ((SettingCommonProtocolActivity) aObjectS335S0100000_48.l0).LLLJL();
        if (((Boolean) obj).booleanValue()) {
            ((SettingCommonProtocolActivity) aObjectS335S0100000_48.l0).f.setChecked(!r1.LJIIIZ());
            return null;
        }
        return null;
    }

    public static final Object invoke$4(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        AbstractViewOnClickListenerC2252161Cyh abstractViewOnClickListenerC2252161Cyh = (AbstractViewOnClickListenerC2252161Cyh) aObjectS335S0100000_48.l0;
        CallScope callScope = (CallScope) obj;
        abstractViewOnClickListenerC2252161Cyh.getClass();
        C1064503zE.LIZ(callScope, new ARunnableS384S0100000_48(abstractViewOnClickListenerC2252161Cyh, 20));
        return callScope.onDefault(new ARunnableS384S0100000_48(abstractViewOnClickListenerC2252161Cyh, 21));
    }

    public static final Object invoke$5(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        AbstractViewOnClickListenerC2252161Cyh abstractViewOnClickListenerC2252161Cyh = (AbstractViewOnClickListenerC2252161Cyh) aObjectS335S0100000_48.l0;
        CallScope callScope = (CallScope) obj;
        abstractViewOnClickListenerC2252161Cyh.getClass();
        callScope.on(4, new ARunnableS384S0100000_48(abstractViewOnClickListenerC2252161Cyh, 7));
        return callScope.onDefault(new Runnable() { // from class: X.1CXm
            @Override // java.lang.Runnable
            public final void run() {
                Log.d("SettingsManager", "default");
            }
        });
    }

    public static final Object invoke$7(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        AbstractViewOnClickListenerC2252161Cyh abstractViewOnClickListenerC2252161Cyh = (AbstractViewOnClickListenerC2252161Cyh) aObjectS335S0100000_48.l0;
        CallScope callScope = (CallScope) obj;
        abstractViewOnClickListenerC2252161Cyh.getClass();
        callScope.on(4, new ARunnableS384S0100000_48(abstractViewOnClickListenerC2252161Cyh, 17));
        return callScope.onDefault(new ARunnableS384S0100000_48(abstractViewOnClickListenerC2252161Cyh, 18));
    }

    public static final Object invoke$10(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            SettingCommonProtocolActivity settingCommonProtocolActivity = (SettingCommonProtocolActivity) aObjectS335S0100000_48.l0;
            settingCommonProtocolActivity.N.setRightText(settingCommonProtocolActivity.getString(R.string.__res_0x7f117f06));
            return null;
        }
        SettingCommonProtocolActivity settingCommonProtocolActivity2 = (SettingCommonProtocolActivity) aObjectS335S0100000_48.l0;
        settingCommonProtocolActivity2.N.setRightText(settingCommonProtocolActivity2.getString(R.string.__res_0x7f117f05));
        return null;
    }

    public static final Object invoke$12(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        PublishDialogFragmentV2 publishDialogFragmentV2 = (PublishDialogFragmentV2) aObjectS335S0100000_48.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", publishDialogFragmentV2.n.getCreationId());
        eventMapBuilder.appendParam("video_type", publishDialogFragmentV2.n.getPublishType());
        eventMapBuilder.appendParam("enter_from", HomepageDetailService.LIZ().LJJIIJZLJL(publishDialogFragmentV2.getActivity()));
        return null;
    }

    public static final Object invoke$13(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        PublishDialogFragmentV2 publishDialogFragmentV2 = (PublishDialogFragmentV2) aObjectS335S0100000_48.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", publishDialogFragmentV2.n.getCreationId());
        eventMapBuilder.appendParam("video_type", publishDialogFragmentV2.n.getPublishType());
        eventMapBuilder.appendParam("enter_from", HomepageDetailService.LIZ().LJJIIJZLJL(publishDialogFragmentV2.getActivity()));
        return null;
    }

    public static final Object invoke$15(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        C2242671CjO c2242671CjO = (C2242671CjO) aObjectS335S0100000_48.l0;
        C19439810un c19439810un = (C19439810un) obj;
        c2242671CjO.getClass();
        c19439810un.LIZ = false;
        c19439810un.LIZLLL = new AObjectS335S0100000_48(c2242671CjO, 16);
        if (c2242671CjO.itemView.getContext() instanceof LifecycleOwner) {
            c19439810un.LJ = (LifecycleOwner) c2242671CjO.itemView.getContext();
            return null;
        }
        return null;
    }

    public static final Object invoke$17(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        C2242661CjN c2242661CjN = (C2242661CjN) aObjectS335S0100000_48.l0;
        C19439810un c19439810un = (C19439810un) obj;
        c2242661CjN.getClass();
        c19439810un.LIZ = false;
        c19439810un.LIZLLL = new AObjectS335S0100000_48(c2242661CjN, 18);
        if (c2242661CjN.itemView.getContext() instanceof LifecycleOwner) {
            c19439810un.LJ = (LifecycleOwner) c2242661CjN.itemView.getContext();
            return null;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        View viewFindViewWithTag;
        DouYinSettingNewVersionActivity douYinSettingNewVersionActivity = (DouYinSettingNewVersionActivity) aObjectS335S0100000_48.l0;
        String str = (String) obj;
        douYinSettingNewVersionActivity.B4();
        if (douYinSettingNewVersionActivity.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(douYinSettingNewVersionActivity.getWindow()) != null) {
            viewFindViewWithTag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(douYinSettingNewVersionActivity.getWindow()).findViewWithTag(str);
        } else {
            viewFindViewWithTag = null;
        }
        ViewGroup viewGroup = (ViewGroup) douYinSettingNewVersionActivity.findViewById(R.id.sr_);
        if ((viewFindViewWithTag instanceof CommonItemView) && viewGroup != null) {
            C2251331CxM.LJFF(douYinSettingNewVersionActivity, viewGroup, (RelativeLayout) viewFindViewWithTag, true, str, true);
        }
        return null;
    }

    public static final Object invoke$6(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        DouYinSettingNewVersionActivity douYinSettingNewVersionActivity = (DouYinSettingNewVersionActivity) aObjectS335S0100000_48.l0;
        CallScope callScope = (CallScope) obj;
        douYinSettingNewVersionActivity.getClass();
        callScope.on(4, new ARunnableS384S0100000_48(douYinSettingNewVersionActivity, 12));
        callScope.on(6, new ARunnableS384S0100000_48(douYinSettingNewVersionActivity, 14));
        callScope.on(5, new ARunnableS384S0100000_48(douYinSettingNewVersionActivity, 16));
        C1064503zE.LIZ(callScope, new ARunnableS384S0100000_48(douYinSettingNewVersionActivity, 19));
        return callScope.onDefault(new ARunnableS162S0000000_38(5));
    }

    public static final Object invoke$9(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        SettingCommonProtocolActivity settingCommonProtocolActivity = (SettingCommonProtocolActivity) aObjectS335S0100000_48.l0;
        CallScope callScope = (CallScope) obj;
        settingCommonProtocolActivity.getClass();
        callScope.on(4, new ARunnableS384S0100000_48(settingCommonProtocolActivity, 2));
        callScope.on(6, new ARunnableS384S0100000_48(settingCommonProtocolActivity, 3));
        C1064503zE.LIZ(callScope, new ARunnableS384S0100000_48(settingCommonProtocolActivity, 5));
        return callScope.onDefault(new ARunnableS369S0100000_33(settingCommonProtocolActivity, 6));
    }

    public static final Object invoke$19(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        Object uid;
        User userLIZIZ;
        C103O result = (C103O) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        List<C103N> list = result.LIZ;
        C1D0W c1d0w = (C1D0W) aObjectS335S0100000_48.l0;
        Iterator<T> it = list.iterator();
        while (true) {
            uid = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = ((C103N) next).LIZ;
            C2253121D0p c2253121D0p = c1d0w.a;
            if (c2253121D0p != null && (userLIZIZ = c2253121D0p.LIZIZ()) != null) {
                uid = userLIZIZ.getUid();
            }
            if (Intrinsics.areEqual(str, uid)) {
                uid = next;
                break;
            }
        }
        C103N c103n = (C103N) uid;
        if (c103n != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("other profile, mate status -> ");
            sb.append(c103n.LIZIZ);
            C2253271D1e.LIZLLL(StringBuilderCache.release(sb));
            ((C1D0W) aObjectS335S0100000_48.l0).b.postValue(new C21293318Em("mate", true));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS335S0100000_48 aObjectS335S0100000_48, Object obj) {
        SettingCommonProtocolActivity settingCommonProtocolActivity = (SettingCommonProtocolActivity) aObjectS335S0100000_48.l0;
        settingCommonProtocolActivity.getClass();
        ILocalMemoryHelper iLocalMemoryHelperLocalMemoryHelper = ((IExternalService) obj).memoriesService().localMemoryHelper();
        boolean userMemoriesEntranceStatus = iLocalMemoryHelperLocalMemoryHelper.getUserMemoriesEntranceStatus();
        CommonItemView commonItemView = settingCommonProtocolActivity.C;
        boolean z = !userMemoriesEntranceStatus;
        commonItemView.setChecked(z);
        iLocalMemoryHelperLocalMemoryHelper.setMemoriesEntranceStatus(z);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("agreement_status", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_new_agreement", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flashback_local_album_agreement_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "lambda$clickPastMemory$15", "(Lcom/ss/android/ugc/aweme/services/IExternalService;)Ljava/lang/Object;", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("agreement_status", z ? 1 : 0);
        eventMapBuilderNewBuilder2.appendParam("is_new_agreement", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flashback_local_album_agreement_status_setting", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "lambda$clickPastMemory$15", "(Lcom/ss/android/ugc/aweme/services/IExternalService;)Ljava/lang/Object;", "0");
        return null;
    }
}
