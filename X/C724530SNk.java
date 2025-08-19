package X;

import Y.ACListenerS54S0100000_17;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.base.functions.FuncBarSettingsModel;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.bottom.event.CanvasModeEvent;
import com.ss.ugc.android.editor.bottom.event.EditModeEvent;
import com.ss.ugc.android.editor.bottom.event.FuncItemClickEvent;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724530SNk extends Fragment implements SceneInterface {
    public static final /* synthetic */ int o = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public boolean d;
    public C724500SNh e;
    public ArrayList<C724500SNh> f;
    public RecyclerView g;
    public View h;
    public C724540SNl j;
    public View k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public C724570SNo f2177m;
    public boolean n;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/ugc/android/editor/bottom/function/FunctionBarFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FunctionBarFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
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

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        if (this.e == null) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        if (C723210SIi.LIZ().LIZJ) {
            this.f = C724600SNr.LIZIZ;
            this.f2177m = ((C0SU0) ThemeStore.LIZJ.getValue()).LIZ;
        }
    }

    public final void uV(C724500SNh c724500SNh, boolean z) {
        String str;
        ViewGroup.LayoutParams layoutParams = null;
        if (c724500SNh != null) {
            str = c724500SNh.LIZLLL;
        } else {
            str = null;
        }
        this.l = str;
        this.e = c724500SNh;
        if (c724500SNh != null) {
            if (!this.n) {
                View view = this.k;
                if (view != null) {
                    view.setVisibility(0);
                }
                if (!z && !Intrinsics.areEqual(this.l, "type_cut_speed") && !Intrinsics.areEqual(this.l, "type_cut_anim")) {
                    ((ImageView) _$_findCachedViewById(R.id.mn7)).setImageResource(R.drawable.__res_0x7f081bbc);
                } else {
                    ((ImageView) _$_findCachedViewById(R.id.mn7)).setImageResource(R.drawable.__res_0x7f081bbb);
                }
            } else {
                View view2 = this.k;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            FuncBarSettingsModel funcBarSettingsModel = C724550SNm.LIZ;
            ArrayList<C724500SNh> arrayListLIZ = C724550SNm.LIZ(c724500SNh.LIZ());
            C724540SNl c724540SNl = this.j;
            if (c724540SNl != null) {
                c724540SNl.setList(arrayListLIZ);
            }
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                layoutParams = recyclerView.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            C724570SNo c724570SNo = this.f2177m;
            if (c724570SNo != null) {
                int i = C724580SNp.LIZ[c724570SNo.LJIIJJI.ordinal()];
                int i2 = 3;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            i2 = 5;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i2 = 17;
                    }
                }
                layoutParams2.gravity = i2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0SNg] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        int i2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i3;
        ImageView imageView;
        int i4;
        RecyclerView recyclerView;
        ViewGroup.LayoutParams layoutParams;
        int i5;
        C724570SNo c724570SNo;
        int i6;
        View view_$_findCachedViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = view;
        C724570SNo c724570SNo2 = this.f2177m;
        if (c724570SNo2 != null && (i6 = c724570SNo2.LIZ) != 0 && (view_$_findCachedViewById = _$_findCachedViewById(R.id.jo4)) != null) {
            view_$_findCachedViewById.setBackground(ContextCompat.getDrawable(requireContext(), i6));
        }
        View view2 = this.h;
        if (view2 != null && (c724570SNo = this.f2177m) != null) {
            int i7 = c724570SNo.LJ;
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = C0SW2.LIZ(i7);
            }
        }
        RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vf8);
        this.g = recyclerView2;
        if (recyclerView2 != null) {
            recyclerView2.setOverScrollMode(2);
        }
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mmk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mn7);
        View view3 = this.k;
        if (view3 != null) {
            if (!this.d && !this.n) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            view3.setVisibility(i5);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS54S0100000_17(this, 90));
        }
        if (!this.d) {
            RecyclerView recyclerView3 = this.g;
            if (recyclerView3 != null) {
                layoutParams = recyclerView3.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
            C724570SNo c724570SNo3 = this.f2177m;
            if (c724570SNo3 != null) {
                int i8 = C724580SNp.LIZ[c724570SNo3.LJIIJJI.ordinal()];
                int i9 = 3;
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 == 3) {
                            i9 = 5;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i9 = 17;
                    }
                }
                layoutParams3.gravity = i9;
            }
        }
        C724570SNo c724570SNo4 = this.f2177m;
        if (c724570SNo4 != null && (i4 = c724570SNo4.LJIIJ) != 0 && (recyclerView = this.g) != null) {
            recyclerView.addItemDecoration(new C0SVQ(i4));
        }
        C724570SNo c724570SNo5 = this.f2177m;
        if (c724570SNo5 != null && (i3 = c724570SNo5.LIZIZ) != 0 && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mn7)) != null) {
            imageView.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), i3));
        }
        C724570SNo c724570SNo6 = this.f2177m;
        if (c724570SNo6 != null && (i2 = c724570SNo6.LIZLLL) != 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mn7)) != null) {
            ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = C0SW2.LIZ(i2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams4);
        }
        C724570SNo c724570SNo7 = this.f2177m;
        if (c724570SNo7 != null && (i = c724570SNo7.LIZJ) != 0) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), i);
            View view4 = this.k;
            if (view4 != null) {
                view4.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
        }
        RecyclerView recyclerView4 = this.g;
        if (recyclerView4 != null) {
            recyclerView4.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.j = new C724540SNl(contextRequireContext, new InterfaceC718300Rzl() { // from class: X.0SNg
            @Override // X.InterfaceC718300Rzl
            public final void LIZ(C724500SNh funcItem) {
                Intrinsics.checkNotNullParameter(funcItem, "funcItem");
                ((FuncItemClickEvent) C724930SOy.LIZ(this.LIZ).get(FuncItemClickEvent.class)).setClickedItem(funcItem);
                if (!((ArrayList) funcItem.LIZ).isEmpty()) {
                    C724530SNk c724530SNk = this.LIZ;
                    c724530SNk.uV(funcItem, false);
                    if (Intrinsics.areEqual(funcItem.LIZLLL, "cut")) {
                        ((EditModeEvent) C724930SOy.LIZ(c724530SNk).get(EditModeEvent.class)).setChangeEditMode(true);
                    }
                    if (Intrinsics.areEqual(funcItem.LIZLLL, "canvas")) {
                        ((CanvasModeEvent) C724930SOy.LIZ(c724530SNk).get(CanvasModeEvent.class)).setChangeCanvasMode(true);
                        c724530SNk.uV(funcItem, false);
                        return;
                    }
                    return;
                }
                C724530SNk c724530SNk2 = this.LIZ;
                c724530SNk2.getClass();
                ((FuncItemClickEvent) C724930SOy.LIZ(c724530SNk2).get(FuncItemClickEvent.class)).setClickedLeafItem(funcItem);
            }
        });
        ArrayList<C724500SNh> arrayList = this.f;
        if (arrayList != null) {
            ArrayList<C724500SNh> arrayListLIZ = C724550SNm.LIZ(arrayList);
            C724540SNl c724540SNl = this.j;
            if (c724540SNl != null) {
                c724540SNl.setList(arrayListLIZ);
            }
        }
        RecyclerView recyclerView5 = this.g;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(this.j);
        }
        HashMap<String, Object> map = C0SO6.LIZ;
        if (((Boolean) C0SO6.LIZ(SettingsKey.DOUYIN_EDIT_MODE, Boolean.FALSE)).booleanValue() && (_$_findCachedViewById(R.id.vp__res_0x7f0a8e58).getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.LayoutParams layoutParams5 = _$_findCachedViewById(R.id.vp__res_0x7f0a8e58).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams5).setMarginStart(C0SW2.LIZ(4.0f));
            ViewGroup.LayoutParams layoutParams6 = _$_findCachedViewById(R.id.vp__res_0x7f0a8e58).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams6).setMarginEnd(C0SW2.LIZ(4.0f));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0f54, viewGroup, false);
    }
}
