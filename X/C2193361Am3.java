package X;

import Y.AObjectS95S0200000_44;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable;
import com.ss.android.ugc.aweme.miniluna.share.SharePlatformMap;
import com.ss.android.ugc.aweme.miniluna.share.sync.ShareCountService;
import com.ss.android.ugc.aweme.minilunaplayer.views.infos.StatsView;
import com.ss.android.ugc.aweme.minilunaplayer.views.infos.share.LunaShareDailyViewModel;
import com.ss.android.ugc.aweme.minilunaplayer.views.infos.share.ShareResultGroup;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.ui.LoadingDialog;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.1Am3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193361Am3 implements InterfaceC2193621AmT<Integer>, InterfaceC1084240eDD {
    public static final List<String> LJIIIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ChannelKey.copyLink.getValue(), ChannelKey.chat_merge.getValue(), ChannelKey.lunaCreateGroup.getValue()});
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final TextView LIZJ;
    public C2193441AmB LIZLLL;
    public Fragment LJ;
    public Dialog LJFF;
    public MDLunaDataSource LJI;
    public MiniLunaPlayParams LJII;
    public LoadingDialog LJIIIIZZ;

    @Override // X.InterfaceC2193621AmT
    public final void LIZJ(List<? extends Pair<String, ? extends Integer>> states) {
        String id;
        MDLunaDataSource mDLunaDataSource;
        Intrinsics.checkNotNullParameter(states, "states");
        Pair pair = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) states);
        Object first = null;
        if (pair != null) {
            first = pair.getFirst();
        }
        MDLunaDataSource mDLunaDataSource2 = this.LJI;
        if (mDLunaDataSource2 != null && (id = mDLunaDataSource2.getId()) != null && Intrinsics.areEqual(id, first) && (mDLunaDataSource = this.LJI) != null) {
            LJI(mDLunaDataSource);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(InterfaceC2193541AmL interfaceC2193541AmL) {
        Fragment fragment;
        FragmentActivity fragmentActivity;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        if (interfaceC2193541AmL instanceof Fragment) {
            fragment = (Fragment) interfaceC2193541AmL;
        } else {
            fragment = null;
        }
        this.LJ = fragment;
        Context context = this.LIZ;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            WeakReference weakReference = new WeakReference(this.LJ);
            LunaShareDailyViewModel lunaShareDailyViewModel = (LunaShareDailyViewModel) ViewModelProviders.of(fragmentActivity).get(LunaShareDailyViewModel.class);
            C2193441AmB c2193441AmB = (C2193441AmB) ViewModelProviders.of(fragmentActivity).get(C2193441AmB.class);
            this.LIZLLL = c2193441AmB;
            if (c2193441AmB != null && (mutableLiveData2 = c2193441AmB.d) != null) {
                C510070Jsg.LIZ(fragmentActivity, mutableLiveData2, new ALambdaS518S0200000_46(this, (C2193361Am3) weakReference, (WeakReference<Fragment>) 123));
            }
            C2193441AmB c2193441AmB2 = this.LIZLLL;
            if (c2193441AmB2 != null && (mutableLiveData = c2193441AmB2.f) != null) {
                C510070Jsg.LIZ(fragmentActivity, mutableLiveData, new ALambdaS930S0100000_46(this, 561));
            }
            lunaShareDailyViewModel.c.observe((LifecycleOwner) this.LIZ, new AObjectS95S0200000_44(this, 16));
        }
        EventBus.getDefault().register(this);
    }

    @Subscribe
    public final void onEvent(ShareCompleteEvent event) {
        InterfaceC2193541AmL interfaceC2193541AmL;
        PageContext pageContextLJIILIIL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (hashCode() == event.sharePackage.getExtras().getInt("music_event_bus_id") && event.sharePackage.getExtras().getString("music_share_type") != null) {
            ShareResultGroup shareResultGroup = ShareResultGroup.IMMessage;
            ActivityResultCaller activityResultCaller = this.LJ;
            MiniLunaCommonParams miniLunaCommonParamsLIZ = null;
            if ((activityResultCaller instanceof InterfaceC2193541AmL) && (interfaceC2193541AmL = (InterfaceC2193541AmL) activityResultCaller) != null && (pageContextLJIILIIL = interfaceC2193541AmL.LJIILIIL()) != null) {
                miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
            }
            MiniLunaLoggerUtil.LJIIIZ("success", shareResultGroup, miniLunaCommonParamsLIZ, this.LJII);
            if (this.LIZLLL != null) {
                C2193441AmB.Yk1(event.sharePackage, SharePlatformMap.IM);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(MDLunaDataSource mDLunaDataSource) {
        int countShared;
        Integer num;
        IPlayable lunaOriginData = mDLunaDataSource.getLunaOriginData();
        if (lunaOriginData instanceof TrackPlayable) {
            countShared = ((TrackPlayable) lunaOriginData).getTrack().getCountShared();
        } else if (lunaOriginData instanceof VideoPlayable) {
            countShared = ((VideoPlayable) lunaOriginData).getVideo().getCountShared();
        } else {
            countShared = 0;
        }
        IPlayable lunaOriginData2 = mDLunaDataSource.getLunaOriginData();
        ShareCountService shareCountServiceLIZ = C2194081AnD.LIZ(C2194531Anw.LJII(lunaOriginData2));
        if (lunaOriginData2 instanceof TrackPlayable) {
            if (shareCountServiceLIZ != null) {
                TrackPlayable trackPlayable = (TrackPlayable) lunaOriginData2;
                String id = trackPlayable.getPlayId();
                Integer numValueOf = Integer.valueOf(trackPlayable.getTrack().getCountShared());
                Intrinsics.checkNotNullParameter(id, "id");
                Object obj = shareCountServiceLIZ.LIZIZ.get(id);
                if (obj == 0) {
                    shareCountServiceLIZ.LIZIZ.put(id, numValueOf);
                } else {
                    numValueOf = obj;
                }
                num = numValueOf;
                if (num != null && countShared < num.intValue()) {
                    this.LIZJ.setText(C2193211Alo.LIZ(num.intValue()));
                    return;
                }
            }
        } else if ((lunaOriginData2 instanceof VideoPlayable) && shareCountServiceLIZ != null) {
            VideoPlayable videoPlayable = (VideoPlayable) lunaOriginData2;
            String id2 = videoPlayable.getPlayId();
            Integer numValueOf2 = Integer.valueOf(videoPlayable.getVideo().getCountShared());
            Intrinsics.checkNotNullParameter(id2, "id");
            Object obj2 = shareCountServiceLIZ.LIZIZ.get(id2);
            if (obj2 == 0) {
                shareCountServiceLIZ.LIZIZ.put(id2, numValueOf2);
            } else {
                numValueOf2 = obj2;
            }
            num = numValueOf2;
            if (num != null) {
                this.LIZJ.setText(C2193211Alo.LIZ(num.intValue()));
                return;
            }
        }
        ShareCountService shareCountServiceLIZ2 = C2194081AnD.LIZ(C2193521AmJ.LIZ(mDLunaDataSource));
        if (shareCountServiceLIZ2 != null) {
            AbstractC2193511AmI.LJI(shareCountServiceLIZ2, mDLunaDataSource.getId(), Integer.valueOf(countShared), true, 4);
        }
        this.LIZJ.setText(C2193211Alo.LIZ(countShared));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ea A[PHI: r3
      0x00ea: PHI (r3v6 java.lang.String) = (r3v2 java.lang.String), (r3v7 java.lang.String) binds: [B:52:0x00b6, B:50:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r12) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2193361Am3.LJ(com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource):void");
    }

    @Override // X.InterfaceC1084240eDD
    public final void LIZ(Context context, SharePackage sharePackage) {
        C1091790ePO.LIZ(sharePackage, context);
    }

    @Override // X.InterfaceC1084240eDD
    public final void LIZIZ(Context context, SharePackage sharePackage) {
        C1091790ePO.LIZJ(sharePackage, context);
    }

    public C2193361Am3(Context context, StatsView parentView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZ = context;
        this.LIZIZ = parentView;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tl__res_0x7f0a8109), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tl_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1084240eDD
    public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
        C1091790ePO.LIZIZ(this, sharePackage, context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        r11 = r22;
     */
    @Override // X.InterfaceC1084240eDD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChannelShare(java.lang.String r22, boolean r23, com.ss.android.ugc.aweme.sharer.ui.SharePackage r24, android.content.Context r25) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2193361Am3.onChannelShare(java.lang.String, boolean, com.ss.android.ugc.aweme.sharer.ui.SharePackage, android.content.Context):void");
    }
}
