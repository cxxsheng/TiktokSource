package X;

import android.graphics.drawable.GradientDrawable;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectCardClickEvent;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectCardDeleteSource;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.SubscribeStatus;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.v2.DirectPlayCloudGameInstanceV2;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.viewmodel.DirectPlayCGCardViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0tj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680550tj0 {
    public static final Map<String, InterfaceC1680580tj3> LIZ = new ConcurrentHashMap();

    public static DirectPlayCGCardViewModel LIZLLL() {
        Fragment fragmentSY0;
        FragmentActivity activity;
        InterfaceC1676770tcu mainFragmentAbility = EzHomePage.INSTANCE.getMainFragmentAbility();
        if (mainFragmentAbility == null || !mainFragmentAbility.tb1() || (fragmentSY0 = mainFragmentAbility.SY0()) == null || fragmentSY0.isDetached() || fragmentSY0.getActivity() == null || (activity = fragmentSY0.getActivity()) == null || activity.getApplication() == null) {
            return null;
        }
        try {
            return (DirectPlayCGCardViewModel) ViewModelProviders.of(fragmentSY0, new ViewModelProvider.Factory() { // from class: X.0jpn
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new DirectPlayCGCardViewModel();
                }
            }).get(DirectPlayCGCardViewModel.class);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.dir4", "gvmod", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return null;
        }
    }

    public static InterfaceC1680580tj3 LIZJ(String str) {
        return (InterfaceC1680580tj3) ((ConcurrentHashMap) LIZ).get(str);
    }

    public static DirectPlayCloudGameInfo LIZIZ(String str) {
        C1680720tjH c1680720tjHLIZLLL;
        InterfaceC1680580tj3 interfaceC1680580tj3LIZJ = LIZJ(str);
        if (interfaceC1680580tj3LIZJ != null && (c1680720tjHLIZLLL = interfaceC1680580tj3LIZJ.LIZLLL()) != null) {
            return c1680720tjHLIZLLL.LIZJ;
        }
        return null;
    }

    public static void LJ(C1680720tjH playContext) {
        String aid;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        LiveData liveData;
        Intrinsics.checkNotNullParameter(playContext, "playContext");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        if (!concurrentHashMap.isEmpty()) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                entry.getKey();
                InterfaceC1680580tj3 interfaceC1680580tj3 = (InterfaceC1680580tj3) entry.getValue();
                if (interfaceC1680580tj3 != null && interfaceC1680580tj3.LJI()) {
                    interfaceC1680580tj3.LJFF();
                } else {
                    interfaceC1680580tj3.release();
                    Aweme aweme = interfaceC1680580tj3.LIZLLL().LIZIZ;
                    if (aweme != null) {
                        DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL = LIZLLL();
                        if (directPlayCGCardViewModelLIZLLL != null && (liveData = (LiveData) directPlayCGCardViewModelLIZLLL.a.getValue()) != null) {
                            interfaceC1659530tB6 = (InterfaceC1659530tB6) liveData.getValue();
                        } else {
                            interfaceC1659530tB6 = null;
                        }
                        LJI(aweme, interfaceC1659530tB6);
                    }
                    it.remove();
                }
            }
        }
        DirectPlayCloudGameInstanceV2 directPlayCloudGameInstanceV2 = new DirectPlayCloudGameInstanceV2(playContext);
        Aweme aweme2 = playContext.LIZIZ;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            ((ConcurrentHashMap) LIZ).put(aid, directPlayCloudGameInstanceV2);
        }
        directPlayCloudGameInstanceV2.LJIILLIIL();
    }

    public static void LJIIIIZZ(C1675280taV c1675280taV) {
        if (c1675280taV != null) {
            c1675280taV.LIZIZ(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ColorUtil.getColorWithAlpha(0.34f, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(0.0f, ViewCompat.MEASURED_STATE_MASK)}), true);
            c1675280taV.LIZIZ(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ColorUtil.getColorWithAlpha(0.85f, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(0.65f, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(0.0f, ViewCompat.MEASURED_STATE_MASK)}), false);
        }
    }

    public static void LIZ(Object obj, String str) {
        DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL = LIZLLL();
        if (directPlayCGCardViewModelLIZLLL == null) {
            C1EWE.LIZIZ(6, "DirectPlayCGManager", "considerNotify =>>> vm is null.");
        } else if (obj instanceof AbstractC1680730tjI) {
            C1680990tji.LIZIZ(directPlayCGCardViewModelLIZLLL.d, str, obj);
        } else {
            if (!(obj instanceof DirectCardClickEvent)) {
                return;
            }
            directPlayCGCardViewModelLIZLLL.e.postValue(new Pair<>(str, obj));
        }
    }

    public static void LJFF(boolean z, InterfaceC1680580tj3 interfaceC1680580tj3) {
        if (C1680930tjc.LIZ.getValue().LIZLLL() && z && interfaceC1680580tj3 != null && interfaceC1680580tj3.LJIIJ() && !interfaceC1680580tj3.LJI()) {
            interfaceC1680580tj3.LIZIZ().LIZLLL(new AbstractC1680750tjK() { // from class: X.0tj1
            });
        }
    }

    public static void LJI(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        Map linkedHashMap;
        if (interfaceC1659530tB6 != null) {
            AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
            String businessId = BusinessIdModel.CLOUD_GAME_INSTANT_PLAY.getBusinessId();
            alienCardTemplateManager.getClass();
            if (AlienCardTemplateManager.LIZLLL(aweme, interfaceC1659530tB6, businessId)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeCard ->>> aid = ");
                sb.append(aweme.getAid());
                sb.append(", real delete.");
                C1EWE.LIZIZ(4, "DirectPlayCGManager", StringBuilderCache.release(sb));
                DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL = LIZLLL();
                if (directPlayCGCardViewModelLIZLLL != null) {
                    C1680990tji<String, AbstractC1680730tjI> c1680990tji = directPlayCGCardViewModelLIZLLL.d;
                    Object aid = aweme.getAid();
                    int i = C1680990tji.LIZIZ;
                    Map<String, AbstractC1680730tjI> map = c1680990tji.LIZ;
                    if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    linkedHashMap.remove(aid);
                    c1680990tji.LIZ = linkedHashMap;
                    c1680990tji.postValue(linkedHashMap);
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("removeCard ->>> failure, aid = ");
            sb2.append(aweme.getAid());
            C1EWE.LIZIZ(6, "DirectPlayCGManager", StringBuilderCache.release(sb2));
        }
    }

    public static void LJIIIZ(VideoItemParams videoItemParams, String str) {
        Aweme aweme;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        Object objCreateFailure;
        JSONObject jSONObject;
        boolean z;
        String str2;
        GameInfo gameInfo;
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = LIZIZ(str);
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo.eventTrack) != null) {
            try {
                String str3 = feedCardEventTrackInfo.businessInfo;
                if (str3 != null) {
                    jSONObject = new JSONObject(str3);
                } else {
                    jSONObject = new JSONObject();
                }
                Set<String> set = C1675600tb1.LIZ;
                if (C1675600tb1.LJII(videoItemParams.getAweme())) {
                    if (directPlayCloudGameInfoLIZIZ != null && (gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo()) != null && gameInfo.getSubscribeStatus() == SubscribeStatus.SUBSCRIBED.getValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    jSONObject.put("main_is_subscribed", str2);
                }
                jSONObject.put("main_card_type", C1675600tb1.LIZIZ(videoItemParams.getAweme()));
                feedCardEventTrackInfo.businessInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.dir4", "umaietra", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public static void LJII(DirectCardDeleteSource deleteType, Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        String aid;
        String aid2;
        String aid3;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        LiveData liveData;
        InterfaceC1659530tB6 interfaceC1659530tB63;
        LiveData liveData2;
        Intrinsics.checkNotNullParameter(deleteType, "deleteType");
        int i = C1680570tj2.LIZ[deleteType.ordinal()];
        String aid4 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
                    if (!concurrentHashMap.isEmpty()) {
                        Iterator it = concurrentHashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            InterfaceC1680580tj3 interfaceC1680580tj3 = (InterfaceC1680580tj3) entry.getValue();
                            LJFF(true, interfaceC1680580tj3);
                            interfaceC1680580tj3.release();
                            Aweme aweme2 = interfaceC1680580tj3.LIZLLL().LIZIZ;
                            if (aweme2 != null) {
                                DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL = LIZLLL();
                                if (directPlayCGCardViewModelLIZLLL != null && (liveData2 = (LiveData) directPlayCGCardViewModelLIZLLL.a.getValue()) != null) {
                                    interfaceC1659530tB63 = (InterfaceC1659530tB6) liveData2.getValue();
                                } else {
                                    interfaceC1659530tB63 = null;
                                }
                                LJI(aweme2, interfaceC1659530tB63);
                            }
                            it.remove();
                        }
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeCardAndGame ->>> refresh_rear awemeId = ");
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            C1EWE.LIZIZ(4, "DirectPlayCGManager", StringBuilderCache.release(sb));
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) LIZ;
            if (!concurrentHashMap2.isEmpty()) {
                Iterator it2 = concurrentHashMap2.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    Object key = entry2.getKey();
                    InterfaceC1680580tj3 interfaceC1680580tj32 = (InterfaceC1680580tj3) entry2.getValue();
                    if (aweme != null) {
                        aid2 = aweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    LJFF(!Intrinsics.areEqual(key, aid2), interfaceC1680580tj32);
                    if (aweme != null) {
                        aid3 = aweme.getAid();
                    } else {
                        aid3 = null;
                    }
                    if (!Intrinsics.areEqual(key, aid3)) {
                        interfaceC1680580tj32.release();
                        Aweme aweme3 = interfaceC1680580tj32.LIZLLL().LIZIZ;
                        if (aweme3 != null) {
                            DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL2 = LIZLLL();
                            if (directPlayCGCardViewModelLIZLLL2 != null && (liveData = (LiveData) directPlayCGCardViewModelLIZLLL2.a.getValue()) != null) {
                                interfaceC1659530tB62 = (InterfaceC1659530tB6) liveData.getValue();
                            } else {
                                interfaceC1659530tB62 = null;
                            }
                            LJI(aweme3, interfaceC1659530tB62);
                        }
                        it2.remove();
                    }
                }
                return;
            }
            return;
        }
        if (aweme != null) {
            LJI(aweme, interfaceC1659530tB6);
            aid4 = aweme.getAid();
        }
        InterfaceC1680580tj3 interfaceC1680580tj3LIZJ = LIZJ(aid4);
        if (interfaceC1680580tj3LIZJ != null) {
            interfaceC1680580tj3LIZJ.release();
        }
        TypeIntrinsics.asMutableMap(LIZ).remove(aid4);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("finishGame ->>> aid = ");
        sb2.append(aid4);
        C1EWE.LIZIZ(4, "DirectPlayCGManager", StringBuilderCache.release(sb2));
    }
}
