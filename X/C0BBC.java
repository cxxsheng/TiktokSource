package X;

import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import Y.ATListenerS616S0100000_6;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.search.impl.search.LiveSearchIntermediateView;
import com.bytedance.android.live.search.impl.search.model.LiveSearchResultParam;
import com.bytedance.android.live.search.impl.search.viewmodel.LiveSearchIntermediateViewModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BBC, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BBC extends C04YA implements C1ELD, C0BBI {
    public static int x = -1;
    public static String y = "";
    public LiveSearchIntermediateView c;
    public C0BBL d;
    public ViewGroup e;
    public EditText f;
    public View g;
    public View h;
    public View j;
    public TextView k;
    public ViewGroup l;
    public View n;
    public LiveSearchIntermediateViewModel p;
    public boolean q;
    public InterfaceC285690B1o r;
    public C0BBD s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1385t;
    public boolean u;
    public ViewGroup w;

    /* renamed from: m, reason: collision with root package name */
    public int f1384m = 2;
    public String o = "";
    public String v = "live_merge";

    @Override // X.C1ELD
    public final void WP(long j) {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/search/impl/search/LiveSearchResultFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveSearchResultFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a218";
    }

    public final boolean isLandscapeScreen() {
        if (!C286110B3e.LIZIZ()) {
            return false;
        }
        return OrientationUtils.LJIIL();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C293600BVz.LIZ(this.f);
    }

    @Override // X.C1ELD
    public final void n9() {
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(uV());
        }
        C0BB7.LIZ(y, "search_bar_outer");
    }

    public static String uV() {
        String[] value = new SSettingKey<String[]>() { // from class: X.0BBG
            {
                String[] strArr = new String[0];
                String[] strArr2 = new String[0];
            }
        }.getValue();
        if (value != null && value.length != 0) {
            if (x < 0) {
                x = (int) (System.currentTimeMillis() % value.length);
            }
            if (x >= value.length) {
                x = 0;
            }
            int i = x;
            String str = value[i];
            y = str;
            x = i + 1;
            return str;
        }
        x = -1;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ab2c);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        y = strLJJIII;
        return strLJJIII;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C0BBL c0bbl;
        RecyclerView.LayoutManager layoutManager;
        LiveSearchIntermediateViewModel liveSearchIntermediateViewModel;
        super.onDestroy();
        C293600BVz.LIZ(this.f);
        this.f1385t = false;
        LiveSearchIntermediateView liveSearchIntermediateView = this.c;
        if (liveSearchIntermediateView != null && (liveSearchIntermediateViewModel = liveSearchIntermediateView.a) != null) {
            liveSearchIntermediateViewModel.Yk1().setValue(0);
        }
        this.o = "";
        if (this.q && this.f1384m == 1 && (c0bbl = this.d) != null) {
            C0BBF.LJFF = c0bbl.h.LJII;
            RecyclerView recyclerView = c0bbl.c;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            C2284061ELp.LIZIZ(layoutManager);
        }
    }

    public final void xV() {
        C0BBL c0bbl;
        LiveSearchIntermediateViewModel liveSearchIntermediateViewModel;
        NextLiveData<Integer> nextLiveDataYk1;
        Integer value;
        LiveSearchIntermediateView liveSearchIntermediateView = this.c;
        if (liveSearchIntermediateView != null && ((liveSearchIntermediateViewModel = liveSearchIntermediateView.a) == null || (nextLiveDataYk1 = liveSearchIntermediateViewModel.Yk1()) == null || (value = nextLiveDataYk1.getValue()) == null || value.intValue() != 1)) {
            liveSearchIntermediateView.LIZ();
            LiveSearchIntermediateViewModel liveSearchIntermediateViewModel2 = liveSearchIntermediateView.a;
            if (liveSearchIntermediateViewModel2 != null) {
                liveSearchIntermediateViewModel2.Yk1().setValue(1);
            }
        }
        this.f1384m = 2;
        C0BBF.LJ = 2;
        if (isLandscapeScreen() && (c0bbl = this.d) != null) {
            C286100B3d c286100B3d = c0bbl.e;
            if (c286100B3d != null) {
                c286100B3d.LLLLIL("", new ArrayList());
            }
            C286100B3d c286100B3d2 = c0bbl.e;
            if (c286100B3d2 != null) {
                c286100B3d2.notifyDataSetChanged();
            }
        }
    }

    public final void zV() {
        C0BBL c0bbl;
        String string;
        Integer value;
        Editable text;
        LiveSearchIntermediateView liveSearchIntermediateView = this.c;
        if (liveSearchIntermediateView != null) {
            EditText editText = this.f;
            if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
                string = "";
            }
            liveSearchIntermediateView.LIZ();
            LiveSearchIntermediateViewModel liveSearchIntermediateViewModel = liveSearchIntermediateView.a;
            if (liveSearchIntermediateViewModel != null && ((value = liveSearchIntermediateViewModel.Yk1().getValue()) == null || value.intValue() != 2 || !TextUtils.equals(string, (CharSequence) ((LiveData) liveSearchIntermediateViewModel.a.getValue()).getValue()))) {
                ((LiveData) liveSearchIntermediateViewModel.a.getValue()).setValue(string);
                liveSearchIntermediateViewModel.Yk1().setValue(2);
            }
        }
        this.f1384m = 2;
        C0BBF.LJ = 2;
        if (isLandscapeScreen() && (c0bbl = this.d) != null) {
            C286100B3d c286100B3d = c0bbl.e;
            if (c286100B3d != null) {
                c286100B3d.LLLLIL("", new ArrayList());
            }
            C286100B3d c286100B3d2 = c0bbl.e;
            if (c286100B3d2 != null) {
                c286100B3d2.notifyDataSetChanged();
            }
        }
    }

    @Override // X.C0BBI
    public final void At(LiveSearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (this.q) {
            wV(param, false);
        }
    }

    @Override // X.C1ELD
    public final void aI(boolean z) {
        uV();
        vV(!z);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C0BBD c0bbd = this.s;
        if (c0bbd != null) {
            c0bbd.run();
        }
    }

    @Override // X.C1ELD
    public final void Ga(boolean z) {
        int i;
        this.q = z;
        View view = this.j;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        if (!this.q) {
            C0BBF.LJFF = null;
            C0BBF.LJ = 0;
            C0BBF.LIZ = "";
            C0BBF.LIZIZ = 0L;
            C0BBF.LIZJ = "";
            C0BBF.LIZLLL = 0;
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        String str2;
        Map<String, String> map;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.p = (LiveSearchIntermediateViewModel) ViewModelProviders.of(activity).get(LiveSearchIntermediateViewModel.class);
            C0BBF.LIZLLL = activity.hashCode();
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null && (map = filter.getMap()) != null && map.containsKey("enter_from_merge")) {
            str = filter.getMap().get("enter_from_merge");
        } else {
            str = "";
        }
        C0BBF.LIZJ = str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getString("search_init_keyword");
            this.u = arguments.getBoolean("home_refresh");
        }
        String str3 = "live_merge";
        if (TextUtils.isEmpty(C0BBF.LIZJ)) {
            str2 = "live_merge";
        } else {
            str2 = C0BBF.LIZJ;
            if (str2 != null) {
            }
            this.v = str3;
        }
        str3 = str2;
        this.v = str3;
    }

    public final void AV(ViewGroup inputContainer) {
        Intrinsics.checkNotNullParameter(inputContainer, "inputContainer");
        this.e = inputContainer;
        this.f = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(inputContainer, R.id.et_search_kw);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(inputContainer, R.id.btn_clear);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(inputContainer, R.id._288_res_0x7f0abd98);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(inputContainer, R.id.ka__res_0x7f0a4648);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(inputContainer, R.id.p_5);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(inputContainer, R.id.x8__res_0x7f0a9e08);
        this.k = textView;
        if (textView != null) {
            textView.setImportantForAccessibility(4);
        }
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(inputContainer, R.id.fl_intput_hint_container);
        EditText editText = this.f;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0BBE
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    View view;
                    View view2;
                    View view3;
                    Intrinsics.checkNotNullParameter(s, "s");
                    C0BBC c0bbc = this.a;
                    String string = s.toString();
                    if (c0bbc.q) {
                        if (!TextUtils.isEmpty(string) && (view3 = c0bbc.n) != null && view3.getVisibility() == 8) {
                            View view4 = c0bbc.n;
                            if (view4 != null) {
                                view4.setVisibility(0);
                            }
                        } else if (TextUtils.isEmpty(string) && (view = c0bbc.n) != null && view.getVisibility() == 0 && (view2 = c0bbc.n) != null) {
                            view2.setVisibility(8);
                        }
                        if (!TextUtils.equals(c0bbc.o, string)) {
                            string.toString();
                            c0bbc.o = string;
                            if (TextUtils.isEmpty(string)) {
                                c0bbc.xV();
                            } else {
                                if (c0bbc.f1384m == 1) {
                                    return;
                                }
                                c0bbc.zV();
                            }
                        }
                    }
                }
            });
        }
        EditText editText2 = this.f;
        if (editText2 != null) {
            ViewCompat.setAccessibilityDelegate(editText2, new C0XHL(this));
        }
        EditText editText3 = this.f;
        if (editText3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText3, new ATListenerS616S0100000_6(this, 4));
        }
        View view = this.n;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 221));
        }
        View view2 = this.j;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 222));
        }
        EditText editText4 = this.f;
        if (editText4 != null) {
            editText4.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0BB9
                /* JADX WARN: Removed duplicated region for block: B:48:0x00ef  */
                @Override // android.widget.TextView.OnEditorActionListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onEditorAction(android.widget.TextView r8, int r9, android.view.KeyEvent r10) {
                    /*
                        Method dump skipped, instructions count: 246
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0BB9.onEditorAction(android.widget.TextView, int, android.view.KeyEvent):boolean");
                }
            });
        }
        LiveAccessibilityHelper.LIZ(this.n, C1621630sBy.LJJIII(R.string.__res_0x7f118dab));
    }

    public final void vV(boolean z) {
        String string;
        Editable text;
        String str;
        if (!this.q) {
            BV(true, !z);
            HashMap map = new HashMap();
            map.put("enter_from", "live_square");
            C2359291HGy.LIZLLL().sendLogWithPrefixCheck("enter_search", false, map, new Object[0]);
            HashMap map2 = new HashMap();
            if (OrientationUtils.LJIIL()) {
                str = "landscape";
            } else {
                str = "portrait";
            }
            map2.put("screen_direction", str);
            map2.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            C2359291HGy.LIZLLL().sendLog("livesdk_drawer_search_click", map2, Room.class);
        }
        if (!this.f1385t) {
            this.s = new C0BBD(this);
            return;
        }
        EditText editText = this.f;
        if (editText != null) {
            editText.setCursorVisible(true);
        }
        EditText editText2 = this.f;
        if (editText2 != null && (text = editText2.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            zV();
        } else {
            xV();
        }
    }

    public final void BV(boolean z, boolean z2) {
        InterfaceC285690B1o interfaceC285690B1o = this.r;
        if (interfaceC285690B1o != null) {
            interfaceC285690B1o.LIZIZ(z);
        }
        if (z) {
            EditText editText = this.f;
            if (editText != null) {
                editText.setHint(y);
            }
            View view = this.g;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.h;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (z2) {
                C0BB7.LIZ(y, "search_bar_inner");
                return;
            }
            return;
        }
        EditText editText2 = this.f;
        if (editText2 != null) {
            editText2.setHint("");
        }
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(y);
        }
        View view3 = this.g;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.h;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        if (!z2) {
            return;
        }
        C0BB7.LIZ(y, "search_bar_outer");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wV(com.bytedance.android.live.search.impl.search.model.LiveSearchResultParam r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BBC.wV(com.bytedance.android.live.search.impl.search.model.LiveSearchResultParam, boolean):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View view;
        View childAt;
        LiveData liveData;
        NextLiveData<Integer> nextLiveDataYk1;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4144, viewGroup, false);
        LiveSearchIntermediateView liveSearchIntermediateView = (LiveSearchIntermediateView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w_2_res_0x7f0a97f6);
        this.c = liveSearchIntermediateView;
        if (liveSearchIntermediateView != null) {
            FragmentActivity activity = getActivity();
            liveSearchIntermediateView.b = this;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            liveSearchIntermediateView.c = childFragmentManager;
            if (activity != null) {
                LiveSearchIntermediateViewModel liveSearchIntermediateViewModel = (LiveSearchIntermediateViewModel) ViewModelProviders.of(activity).get(LiveSearchIntermediateViewModel.class);
                liveSearchIntermediateView.a = liveSearchIntermediateViewModel;
                if (liveSearchIntermediateViewModel != null && (nextLiveDataYk1 = liveSearchIntermediateViewModel.Yk1()) != null) {
                    nextLiveDataYk1.observe(this, liveSearchIntermediateView.f);
                }
            }
        }
        LiveSearchIntermediateView liveSearchIntermediateView2 = this.c;
        if (liveSearchIntermediateView2 != null) {
            liveSearchIntermediateView2.setOnDispatchTouchEventListener(new C0BBB() { // from class: X.0BBA
                @Override // X.C0BBB
                public void onDispatchTouchEvent(MotionEvent ev) {
                    LiveSearchIntermediateViewModel liveSearchIntermediateViewModel2;
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    if (ev.getActionMasked() == 0 && (liveSearchIntermediateViewModel2 = this.LIZ.p) != null) {
                        Boolean bool = (Boolean) ((LiveData) liveSearchIntermediateViewModel2.d.getValue()).getValue();
                        if (bool == null || bool.booleanValue()) {
                            C293600BVz.LIZ(this.LIZ.f);
                            EditText editText = this.LIZ.f;
                            if (editText != null) {
                                editText.setCursorVisible(false);
                            }
                        }
                    }
                }
            });
        }
        LiveSearchIntermediateViewModel liveSearchIntermediateViewModel2 = this.p;
        if (liveSearchIntermediateViewModel2 != null && (liveData = (LiveData) liveSearchIntermediateViewModel2.e.getValue()) != null) {
            liveData.observe(this, new AObjectS146S0100000_6(this, 64));
        }
        this.f1385t = true;
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("bundle_need_show_input_container_inside", false)) {
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o_n_res_0x7f0a65d9);
            viewGroup2.setVisibility(0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d4146, viewGroup2, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            viewGroup2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            Intrinsics.checkNotNull(viewGroup2);
            AV(viewGroup2);
            this.w = viewGroup2;
        }
        ViewGroup viewGroup3 = this.e;
        ViewGroup.LayoutParams layoutParams = null;
        if (viewGroup3 != null && (childAt = viewGroup3.getChildAt(0)) != null && isLandscapeScreen()) {
            childAt.setBackgroundResource(R.drawable.__res_0x7f087151);
        }
        EditText editText = this.f;
        if (editText != null) {
            editText.setImeOptions(268435459);
        }
        if (isLandscapeScreen() && (view = this.j) != null) {
            view.setPadding(C1621630sBy.LIZJ(16.0f), 0, 0, 0);
        }
        if ("V2005A".equals(Build.MODEL) && C0HJN.LIZLLL()) {
            ViewGroup viewGroup4 = this.w;
            if (viewGroup4 != null) {
                layoutParams = viewGroup4.getLayoutParams();
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).topMargin = C1621630sBy.LIZJ(25.0f);
                ViewGroup viewGroup5 = this.w;
                if (viewGroup5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup5, layoutParams);
                }
            }
        }
        C0BBD c0bbd = this.s;
        if (c0bbd != null) {
            c0bbd.run();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
