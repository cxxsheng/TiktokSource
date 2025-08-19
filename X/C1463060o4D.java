package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0o4D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463060o4D extends C04YA {
    public static final /* synthetic */ int l = 0;
    public AbsOpenFeaturePanelViewModel d;
    public Long g;
    public C1463380o4j h;
    public C1462800o3n j;
    public final C849740XEz k;
    public Map<Integer, View> c = new LinkedHashMap();
    public final C1440380nTd e = new C1440380nTd();
    public final long f = 2;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcastgame/openplatform/feature_panel/view/in_live/LiveOpenFeatureSearchFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveOpenFeatureSearchFragment";
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.05oT] */
    public C1463060o4D() {
        final C849740XEz c849740XEz = new C849740XEz();
        c849740XEz.LLLLJI(String.class, new C1465905hm(new InterfaceC1465805hl() { // from class: X.05oT
            @Override // X.InterfaceC1465805hl
            public final void LIZ(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                C1463060o4D c1463060o4D = this.LIZ;
                ((TextView) c1463060o4D._$_findCachedViewById(R.id.w8e)).setText(name);
                ((EditText) c1463060o4D._$_findCachedViewById(R.id.w8e)).setSelection(name.length());
                c1463060o4D.vV();
            }

            @Override // X.InterfaceC1465805hl
            public final void LIZIZ(String keyWord) {
                Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                List<?> list = c849740XEz.a;
                Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
                TypeIntrinsics.asMutableCollection(list).remove(keyWord);
                if (c849740XEz.a.size() < 1) {
                    UtilityKotlinExtentionsKt.LJIJI(this.LIZ._$_findCachedViewById(R.id.dux));
                }
                c849740XEz.notifyDataSetChanged();
            }
        }));
        this.k = c849740XEz;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        super.onDestroyView();
        Context context = getContext();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        C1321640kO7.LIZ(context, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        ((LinkedHashMap) this.c).clear();
    }

    public final void uV() {
        _$_findCachedViewById(R.id.w8g).setVisibility(8);
        _$_findCachedViewById(R.id.vqn).setVisibility(8);
        UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.loading_view));
    }

    public final void vV() {
        InterfaceC1463110o4I interfaceC1463110o4ICl1;
        C1463380o4j c1463380o4j;
        InterfaceC1463110o4I interfaceC1463110o4ICl12;
        List<C1462500o3J> list;
        String string = StringsKt__StringsKt.trim((CharSequence) ((EditText) _$_findCachedViewById(R.id.w8e)).getText().toString()).toString();
        if (!TextUtils.isEmpty(string)) {
            wV(false);
            _$_findCachedViewById(R.id.dux).setVisibility(8);
            C1321640kO7.LIZ(getContext(), _$_findCachedViewById(R.id.w8e));
            UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.loading_view));
            if (C1424180n3V.LIZ.getValue().LIZIZ() && (c1463380o4j = this.h) != null && c1463380o4j.LIZ == 6) {
                AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = this.d;
                if (absOpenFeaturePanelViewModel != null && (interfaceC1463110o4ICl12 = absOpenFeaturePanelViewModel.cl1()) != null) {
                    C1463380o4j c1463380o4j2 = this.h;
                    if (c1463380o4j2 != null) {
                        list = c1463380o4j2.LIZIZ;
                    } else {
                        list = null;
                    }
                    interfaceC1463110o4ICl12.LIZLLL(string, list);
                    return;
                }
                return;
            }
            AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel2 = this.d;
            if (absOpenFeaturePanelViewModel2 == null || (interfaceC1463110o4ICl1 = absOpenFeaturePanelViewModel2.cl1()) == null) {
                return;
            }
            interfaceC1463110o4ICl1.LJ(this.f, this.g, string);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        super.onCreate(bundle);
        Long lValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        }
        this.g = lValueOf;
        this.d = C1463100o4H.LIZ(this);
    }

    public final void wV(boolean z) {
        if (z) {
            RecyclerView.Adapter adapter = ((RecyclerView) _$_findCachedViewById(R.id.vqm)).getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.vqm));
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.vqm));
    }

    public final void xV(List<C1462500o3J> list) {
        String string = ((EditText) _$_findCachedViewById(R.id.w8e)).getText().toString();
        boolean z = true;
        if (string != null && string.length() != 0) {
            if (list == null || list.isEmpty()) {
                z = false;
            }
            if (!z) {
                UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.w8g));
                UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.loading_view));
                UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.vqn));
                return;
            }
            this.e.LIZJ();
            for (C1462500o3J c1462500o3J : list) {
                c1462500o3J.y = this.e.LIZLLL(c1462500o3J.l, c1462500o3J.x);
            }
            UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.loading_view));
            this.k.notifyDataSetChanged();
            UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.vqn));
            UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.w8g));
            C1462800o3n c1462800o3n = this.j;
            if (c1462800o3n == null) {
                return;
            }
            c1462800o3n.setData(list);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC1463240o4V interfaceC1463240o4VYk1;
        List<?> listEmptyList;
        RecyclerView.Adapter adapter;
        C1463380o4j c1463380o4j;
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue;
        NextLiveData<C1463150o4M> nextLiveData;
        NextLiveData<C1463150o4M> nextLiveData2;
        C1463150o4M value;
        List<C1463380o4j> list;
        NextLiveData<Integer> nextLiveData3;
        Integer value2;
        NextLiveData<List<C1462500o3J>> nextLiveData4;
        InterfaceC1463110o4I interfaceC1463110o4ICl1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = this.d;
        C1463380o4j c1463380o4j2 = null;
        if (absOpenFeaturePanelViewModel != null) {
            interfaceC1463240o4VYk1 = absOpenFeaturePanelViewModel.Yk1();
        } else {
            interfaceC1463240o4VYk1 = null;
        }
        if (!(interfaceC1463240o4VYk1 instanceof InterfaceC1462830o3q)) {
            interfaceC1463240o4VYk1 = null;
        }
        ArrayList arrayList = new ArrayList();
        C1424180n3V c1424180n3V = C1424180n3V.LIZ;
        if (c1424180n3V.getValue().LIZIZ()) {
            arrayList.add(new C1462710o3e(interfaceC1463240o4VYk1));
        }
        arrayList.add(new C1462700o3d(interfaceC1463240o4VYk1));
        this.j = new C1462800o3n(null, CollectionsKt__CollectionsKt.emptyList(), arrayList);
        C849740XEz c849740XEz = this.k;
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel2 = this.d;
        if (absOpenFeaturePanelViewModel2 == null || (interfaceC1463110o4ICl1 = absOpenFeaturePanelViewModel2.cl1()) == null || (listEmptyList = interfaceC1463110o4ICl1.LIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c849740XEz.a = listEmptyList;
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel3 = this.d;
        if (absOpenFeaturePanelViewModel3 != null && (nextLiveData4 = absOpenFeaturePanelViewModel3.s) != null) {
            nextLiveData4.observe(this, new AObjectS167S0100000_30(this, 40));
        }
        if (c1424180n3V.getValue().LJFF()) {
            AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel4 = this.d;
            if (absOpenFeaturePanelViewModel4 != null && (nextLiveData3 = absOpenFeaturePanelViewModel4.n) != null && (value2 = nextLiveData3.getValue()) != null) {
                iIntValue = value2.intValue();
            } else {
                iIntValue = 0;
            }
            AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel5 = this.d;
            if (absOpenFeaturePanelViewModel5 != null && (nextLiveData2 = absOpenFeaturePanelViewModel5.l) != null && (value = nextLiveData2.getValue()) != null && (list = value.LIZJ) != null) {
                c1463380o4j2 = (C1463380o4j) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue);
            }
            this.h = c1463380o4j2;
            AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel6 = this.d;
            if (absOpenFeaturePanelViewModel6 != null && (nextLiveData = absOpenFeaturePanelViewModel6.l) != null) {
                nextLiveData.observe(this, new C1303604wh(new ALambdaS914S0100000_30(this, 692)));
            }
        }
        uV();
        ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.w8g).getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = C1621630sBy.LIZJ(114.0f);
        }
        ViewGroup.LayoutParams layoutParams3 = _$_findCachedViewById(R.id.xfh).getLayoutParams();
        if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
            layoutParams.width = C1621630sBy.LIZJ(180.0f);
            layoutParams.height = C1621630sBy.LIZJ(120.0f);
        }
        ImageLoader.LJIIJ((HSImageView) _$_findCachedViewById(R.id.xfh), "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/img_empty_search.png");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c2o), new ACListenerS65S0100000_28(this, 3));
        _$_findCachedViewById(R.id.c2o).setVisibility(0);
        if (c1424180n3V.getValue().LJFF() && (c1463380o4j = this.h) != null && c1463380o4j.LIZ == 6) {
            ((TextView) _$_findCachedViewById(R.id.w8e)).setHint("搜索互动工具");
        } else {
            ((TextView) _$_findCachedViewById(R.id.w8e)).setHint("搜索小程序");
        }
        ((TextView) _$_findCachedViewById(R.id.w8e)).setImeOptions(3);
        ((TextView) _$_findCachedViewById(R.id.w8e)).setSingleLine(true);
        ((TextView) _$_findCachedViewById(R.id.w8e)).setInputType(1);
        ((TextView) _$_findCachedViewById(R.id.w8e)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05om
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 3 && i != 4 && i != 6 && (keyEvent == null || keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                    return false;
                }
                this.a.vV();
                return true;
            }
        });
        ((TextView) _$_findCachedViewById(R.id.w8e)).addTextChangedListener(new TextWatcher() { // from class: X.0o4G
            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                boolean z;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ((ImageView) this.a._$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(4);
                } else {
                    ((ImageView) this.a._$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(0);
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                int itemCount;
                Intrinsics.checkNotNullParameter(s, "s");
                this.a.wV(true);
                RecyclerView.Adapter adapter2 = ((RecyclerView) this.a._$_findCachedViewById(R.id.vqm)).getAdapter();
                if (adapter2 != null) {
                    itemCount = adapter2.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (itemCount >= 1) {
                    UtilityKotlinExtentionsKt.LJIL(this.a._$_findCachedViewById(R.id.dux));
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(this.a._$_findCachedViewById(R.id.dux));
                }
                this.a.uV();
            }
        });
        _$_findCachedViewById(R.id.w8e).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.055V
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                if (z) {
                    Editable text = ((EditText) this.a._$_findCachedViewById(R.id.w8e)).getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (text.length() == 0) {
                        ((ImageView) this.a._$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(4);
                        return;
                    } else {
                        ((ImageView) this.a._$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(0);
                        return;
                    }
                }
                ((ImageView) this.a._$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(4);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.du__res_0x7f0a1d2c), new ACListenerS40S0100000_2(this, 294));
        ((ImageView) _$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.dux), new ACListenerS40S0100000_2(this, 295));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.vqm);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setStackFromEnd(true);
        linearLayoutManager.setReverseLayout(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        ((RecyclerView) _$_findCachedViewById(R.id.vqm)).setAdapter(this.k);
        _$_findCachedViewById(R.id.w8e).setFocusable(true);
        _$_findCachedViewById(R.id.w8e).setFocusableInTouchMode(true);
        _$_findCachedViewById(R.id.w8e).requestFocus();
        C1321640kO7.LIZIZ(getContext(), _$_findCachedViewById(R.id.w8e));
        if (_$_findCachedViewById(R.id.vqm).getVisibility() == 0 && (adapter = ((RecyclerView) _$_findCachedViewById(R.id.vqm)).getAdapter()) != null && adapter.getItemCount() >= 1) {
            UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.dux));
        } else {
            UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.dux));
        }
        _$_findCachedViewById(R.id.vqn).setVisibility(8);
        _$_findCachedViewById(R.id.vqn).setOverScrollMode(2);
        ((RecyclerView) _$_findCachedViewById(R.id.vqn)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.vqn)).setAdapter(this.j);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fe3, viewGroup, false);
    }
}
