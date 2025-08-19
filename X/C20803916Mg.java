package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20803916Mg extends C04OW {
    public static final /* synthetic */ int p = 0;
    public FeedItem e;
    public C20538015Hz f;
    public C15C1 g;
    public View h;
    public View j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f4284m;
    public final C20804016Mh n = C273960Ahj.LIZ();
    public C15BX o;

    @Override // X.InterfaceC275220Ajl
    public final void forceSmoothExit() {
    }

    @Override // X.C04OW, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/antiaddiction/LiveAntiAddictionFragmentV2";
    }

    @Override // X.C04OW, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveAntiAddictionFragmentV2";
    }

    @Override // X.InterfaceC275220Ajl
    public final LiveMode getStreamType() {
        return null;
    }

    @Override // X.InterfaceC275220Ajl
    public final void onSlide() {
    }

    @Override // X.InterfaceC1130204Nl
    public final ILivePlatformPlayer roomPlayerContext() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C20804016Mh c20804016Mh = this.n;
        if (c20804016Mh != null && c20804016Mh.i) {
            this.l = System.currentTimeMillis();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f4284m += System.currentTimeMillis() - this.l;
        this.l = 0L;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        String str;
        String str2;
        String str3;
        C0B36 liveOntologyRecord;
        String enterFromMerge;
        ALogger.d("LiveAntiAddictionFragmentV2", "LiveAntiAddictionFragment onDestroyView");
        super.onDestroyView();
        C20804016Mh c20804016Mh = this.n;
        if (c20804016Mh != null && c20804016Mh.i) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C20804016Mh c20804016Mh2 = this.n;
            String str4 = "";
            if (c20804016Mh2 == null || (str = c20804016Mh2.b) == null) {
                str = "";
            }
            linkedHashMap.put("enter_from_merge", str);
            C20804016Mh c20804016Mh3 = this.n;
            if (c20804016Mh3 == null || (str2 = c20804016Mh3.c) == null) {
                str2 = "";
            }
            linkedHashMap.put("enter_method", str2);
            C20804016Mh c20804016Mh4 = this.n;
            if (c20804016Mh4 == null || (str3 = c20804016Mh4.d) == null) {
                str3 = "";
            }
            linkedHashMap.put("action_type", str3);
            linkedHashMap.put("addiction_notice_type", String.valueOf(0));
            linkedHashMap.put("duration", String.valueOf(this.f4284m));
            C2359291HGy.LIZLLL().sendLog("livesdk_anti_addiction_notice_stay_time", linkedHashMap, new Object[0]);
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
            Long lValueOf = Long.valueOf(this.f4284m);
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null && (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) != null) {
                str4 = enterFromMerge;
            }
            iHostBusiness.reportAntiAddictionStayTime(lValueOf, str4, 0, this.g);
            if (this.n != null) {
                C20804016Mh.Zk1(false, false);
            }
        }
        C20804016Mh c20804016Mh5 = this.n;
        if (c20804016Mh5 != null) {
            c20804016Mh5.i = false;
            LiveVerticalViewPager liveVerticalViewPager = c20804016Mh5.e;
            if (liveVerticalViewPager != null) {
                liveVerticalViewPager.setCanScroll(true);
            }
        }
        if (this.k) {
            UIUtils.setViewVisibility(this.j, 0);
        }
        this.k = false;
        C15BX c15bx = this.o;
        if (c15bx != null) {
            ((C15B0) c15bx).LIZ.release();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        String str;
        String str2;
        String str3;
        LiveVerticalViewPager liveVerticalViewPager;
        C20804016Mh c20804016Mh;
        Integer numValueOf;
        super.setUserVisibleHint(z);
        if (z) {
            this.l = System.currentTimeMillis();
            this.f4284m = 0L;
            View view = this.j;
            if (view != null && view.getVisibility() == 0) {
                UIUtils.setViewVisibility(this.j, 8);
                this.k = true;
            }
            C20804016Mh c20804016Mh2 = this.n;
            if (c20804016Mh2 != null) {
                c20804016Mh2.i = true;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C20804016Mh c20804016Mh3 = this.n;
            String str4 = "";
            if (c20804016Mh3 == null || (str = c20804016Mh3.b) == null) {
                str = "";
            }
            linkedHashMap.put("enter_from_merge", str);
            C20804016Mh c20804016Mh4 = this.n;
            if (c20804016Mh4 == null || (str2 = c20804016Mh4.c) == null) {
                str2 = "";
            }
            linkedHashMap.put("enter_method", str2);
            C20804016Mh c20804016Mh5 = this.n;
            if (c20804016Mh5 == null || (str3 = c20804016Mh5.d) == null) {
                str3 = "";
            }
            linkedHashMap.put("action_type", str3);
            C20538015Hz c20538015Hz = this.f;
            if (c20538015Hz != null && (numValueOf = Integer.valueOf(c20538015Hz.LIZJ)) != null) {
                if (numValueOf.intValue() == 2) {
                    str4 = "auto";
                } else if (numValueOf.intValue() == 3) {
                    str4 = "stop";
                } else if (numValueOf.intValue() == 4) {
                    str4 = "rest";
                } else if (numValueOf.intValue() == 5 || numValueOf.intValue() == 16) {
                    str4 = "sleep";
                }
            }
            linkedHashMap.put("notice_type", str4);
            C2359291HGy.LIZLLL().sendLog("livesdk_anti_addiction_notice_show", linkedHashMap, new Object[0]);
            C15BX c15bx = this.o;
            if (c15bx != null) {
                ((C15B0) c15bx).LIZ.LIZLLL();
            }
            if (this.o == null && (c20804016Mh = this.n) != null) {
                c20804016Mh.al1(this.e);
            }
            C20804016Mh c20804016Mh6 = this.n;
            if (c20804016Mh6 != null && (liveVerticalViewPager = c20804016Mh6.e) != null) {
                liveVerticalViewPager.setCanScroll(false);
            }
            if (this.n != null) {
                ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).markRemindEventShown(this.f, this.g);
            }
            if (this.n != null) {
                C20804016Mh.Zk1(true, false);
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Object parent;
        ViewParent parent2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.h;
        if (view2 != null && (parent2 = view2.getParent()) != null) {
            parent = parent2.getParent();
        } else {
            parent = null;
        }
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, R.id.bky);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C20538015Hz c20538015Hz;
        C15C1 c15c1;
        Object obj;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewGroup view = null;
        if (getContext() == null) {
            return null;
        }
        C20804016Mh c20804016Mh = this.n;
        if (c20804016Mh != null) {
            c20538015Hz = c20804016Mh.f;
        } else {
            c20538015Hz = null;
        }
        this.f = c20538015Hz;
        if (c20804016Mh != null) {
            c15c1 = c20804016Mh.g;
        } else {
            c15c1 = null;
        }
        this.g = c15c1;
        if (c20538015Hz != null) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
            Context context = getContext();
            C15B7 c15b7 = new C15B7() { // from class: X.16Mf
                @Override // X.C15B7
                public final void LIZ() {
                    C20803916Mg c20803916Mg = this.LIZ;
                    C20804016Mh c20804016Mh2 = c20803916Mg.n;
                    if (c20804016Mh2 != null) {
                        c20804016Mh2.al1(c20803916Mg.e);
                    }
                }

                @Override // X.C15B7
                public final void LIZJ(String action) {
                    String str;
                    String str2;
                    String str3;
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(action, "action");
                    C20538015Hz c20538015Hz2 = this.LIZ.f;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C20804016Mh c20804016MhLIZ = C273960Ahj.LIZ();
                    String str4 = "";
                    if (c20804016MhLIZ == null || (str = c20804016MhLIZ.b) == null) {
                        str = "";
                    }
                    linkedHashMap.put("enter_from_merge", str);
                    C20804016Mh c20804016MhLIZ2 = C273960Ahj.LIZ();
                    if (c20804016MhLIZ2 == null || (str2 = c20804016MhLIZ2.c) == null) {
                        str2 = "";
                    }
                    linkedHashMap.put("enter_method", str2);
                    C20804016Mh c20804016MhLIZ3 = C273960Ahj.LIZ();
                    if (c20804016MhLIZ3 == null || (str3 = c20804016MhLIZ3.d) == null) {
                        str3 = "";
                    }
                    linkedHashMap.put("action_type", str3);
                    if (c20538015Hz2 != null && (numValueOf = Integer.valueOf(c20538015Hz2.LIZJ)) != null) {
                        if (numValueOf.intValue() == 2) {
                            str4 = "auto";
                        } else if (numValueOf.intValue() == 3) {
                            str4 = "stop";
                        } else if (numValueOf.intValue() == 4) {
                            str4 = "rest";
                        } else if (numValueOf.intValue() == 5 || numValueOf.intValue() == 16) {
                            str4 = "sleep";
                        }
                    }
                    linkedHashMap.put("notice_type", str4);
                    linkedHashMap.put("action", action);
                    C2359291HGy.LIZLLL().sendLog("livesdk_anti_addiction_notice_click", linkedHashMap, new Object[0]);
                }
            };
            C15C1 c15c12 = this.g;
            if (c15c12 != null) {
                obj = c15c12.LJI;
            } else {
                obj = null;
            }
            this.o = iHostBusiness.createLiveV2UserMask(context, this, c15b7, obj);
        }
        C15BX c15bx = this.o;
        if (c15bx != null) {
            view = ((C15B0) c15bx).LIZ.getView();
        }
        this.h = view;
        return view;
    }
}
