package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.lyricdelegate.LongLyricsNavigationDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AmX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193661AmX extends AbstractC2193681AmZ {
    public static final /* synthetic */ int r = 0;
    public final InterfaceC1363350lTO p;
    public final InterfaceC2193831Amo q;

    @Override // X.AbstractC2193681AmZ, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/minilunaplayer/views/lyrics/longlyrics/LongLyricsFragment";
    }

    @Override // X.AbstractC2193681AmZ, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LongLyricsFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d240c;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        return null;
    }

    public C2193661AmX() {
        this(null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        EventBusWrapper.postUseMainThread(new C405820Fov(false));
        super.onDetach();
        InterfaceC2193831Amo interfaceC2193831Amo = this.q;
        if (interfaceC2193831Amo != null) {
            interfaceC2193831Amo.onExit();
        }
    }

    @Override // X.AbstractC2193681AmZ
    public final void HV() {
        GV(new InterfaceC2193721Amd(this) { // from class: X.1Amc
            public final MDBaseFragment LIZ;

            @Override // X.InterfaceC2193721Amd
            public final void onActivityCreated(Bundle bundle) {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onCreate(Bundle bundle) {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onDestroy() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onDestroyView() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onPause() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onResume() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onStart() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onStop() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onViewStateRestored(Bundle bundle) {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onSaveInstanceState(Bundle outState) {
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            {
                Intrinsics.checkNotNullParameter(this, "mHostFragment");
                this.LIZ = this;
            }

            @Override // X.InterfaceC2193721Amd
            public final void onViewCreated(View view, Bundle bundle) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Intrinsics.checkNotNullParameter(view, "view");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i1i);
                ViewGroup.LayoutParams layoutParams = null;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.bottomMargin = C2198441AuF.LIZ(this.LIZ).b;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
                }
            }

            @Override // X.InterfaceC2193721Amd
            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                return null;
            }
        });
        GV(new InterfaceC2193721Amd(this) { // from class: X.0WNs
            @Override // X.InterfaceC2193721Amd
            public final void onActivityCreated(Bundle bundle) {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onCreate(Bundle bundle) {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onDestroy() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onDestroyView() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onPause() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onResume() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onStart() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onStop() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onViewStateRestored(Bundle bundle) {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onSaveInstanceState(Bundle outState) {
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            {
                Intrinsics.checkNotNullParameter(this, "mHostFragment");
            }

            @Override // X.InterfaceC2193721Amd
            public final void onViewCreated(View view, Bundle bundle) {
                Intrinsics.checkNotNullParameter(view, "view");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tlj);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tmj);
            }

            @Override // X.InterfaceC2193721Amd
            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                return null;
            }
        });
        GV(new LongLyricsNavigationDelegate(this, this.p, this.e));
        GV(new InterfaceC2193721Amd(this) { // from class: X.0WNr
            public final MDBaseFragment LIZ;

            @Override // X.InterfaceC2193721Amd
            public final void onActivityCreated(Bundle bundle) {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onCreate(Bundle bundle) {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onDestroy() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onDestroyView() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onStart() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onStop() {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onViewStateRestored(Bundle bundle) {
            }

            @Override // X.InterfaceC2193721Amd
            public final void onPause() {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity.getWindow(), 128);
                }
            }

            @Override // X.InterfaceC2193721Amd
            public final void onResume() {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), 128);
                }
            }

            @Override // X.InterfaceC2193721Amd
            public final void onSaveInstanceState(Bundle outState) {
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            {
                Intrinsics.checkNotNullParameter(this, "mHostFragment");
                this.LIZ = this;
            }

            @Override // X.InterfaceC2193721Amd
            public final void onViewCreated(View view, Bundle bundle) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.InterfaceC2193721Amd
            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                return null;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final HashMap<String, String> xV() {
        C2194581Ao1 current;
        String id;
        String str;
        MDLunaDataSource mDLunaDataSource;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        InterfaceC1363350lTO interfaceC1363350lTO = this.p;
        IPlayable lunaOriginData = null;
        if (interfaceC1363350lTO != null && (abstractC2194381AnhLJLLLL = interfaceC1363350lTO.LJLLLL()) != null) {
            current = abstractC2194381AnhLJLLLL.getCurrent();
        } else {
            current = null;
        }
        HashMap<String, String> map = new HashMap<>();
        if (current == null || (id = current.getId()) == null) {
            id = "";
        }
        map.put("group_id", id);
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        }
        if (lunaOriginData instanceof TrackPlayable) {
            str = "track";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        map.put("group_type", str);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        EventBusWrapper.postUseMainThread(new C405820Fov(true));
        InterfaceC2193831Amo interfaceC2193831Amo = this.q;
        if (interfaceC2193831Amo != null) {
            interfaceC2193831Amo.onEnter();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2193661AmX(InterfaceC1363350lTO interfaceC1363350lTO, InterfaceC2193831Amo interfaceC2193831Amo) {
        super(new Page(null, MiniLunaPage.LONG_LYRICS, null));
        MiniLunaPage.Companion.getClass();
        this.p = interfaceC1363350lTO;
        this.q = interfaceC2193831Amo;
    }
}
