package X;

import Y.ASListenerS0S0001000_29;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.sticker.text.TextTemplateCategoryDetailAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lOY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360350lOY extends Fragment implements SceneInterface {
    public static final /* synthetic */ int l = 0;
    public C1355040lFz c;
    public C1360360lOZ d;
    public RecyclerView.RecycledViewPool e;
    public InterfaceC1360390lOc f;
    public RecyclerView g;
    public GridLayoutManager h;
    public TextTemplateCategoryDetailAdapter j;
    public C1360500lOn k;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/text/TextTemplateCategoryDetailFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TextTemplateCategoryDetailFragment";
    }

    public final void uV(Effect effect) {
        RecyclerView recyclerView;
        TextTemplateCategoryDetailAdapter textTemplateCategoryDetailAdapter = this.j;
        if (textTemplateCategoryDetailAdapter != null && effect != null) {
            Iterator it = ((ArrayList) textTemplateCategoryDetailAdapter.d).iterator();
            final int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((C1359930lNs) next).LIZ.getEffectId(), effect.getEffectId())) {
                    if (i >= 0 && (recyclerView = this.g) != null) {
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0lOb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1360350lOY c1360350lOY = this.a;
                                C1360500lOn c1360500lOn = c1360350lOY.k;
                                if (c1360500lOn != null) {
                                    c1360500lOn.setTargetPosition(i);
                                    GridLayoutManager gridLayoutManager = c1360350lOY.h;
                                    if (gridLayoutManager != null) {
                                        gridLayoutManager.startSmoothScroll(c1360500lOn);
                                    }
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                i = i2;
            }
        }
    }

    public final void vV(Effect effect) {
        TextTemplateCategoryDetailAdapter textTemplateCategoryDetailAdapter = this.j;
        if (textTemplateCategoryDetailAdapter != null) {
            Effect effect2 = textTemplateCategoryDetailAdapter.e;
            textTemplateCategoryDetailAdapter.e = effect;
            Iterator it = ((ArrayList) textTemplateCategoryDetailAdapter.d).iterator();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1359930lNs c1359930lNs = (C1359930lNs) next;
                if (effect2 != null && Intrinsics.areEqual(c1359930lNs.LIZ.getEffectId(), effect2.getEffectId())) {
                    i2 = i;
                }
                if (effect != null) {
                    if (!Intrinsics.areEqual(c1359930lNs.LIZ.getEffectId(), effect.getEffectId())) {
                        i = i3;
                    }
                    i3 = i;
                }
                i = i4;
            }
            if (i2 != -1) {
                textTemplateCategoryDetailAdapter.notifyItemChanged(i2);
            }
            if (i3 != -1 && i2 != i3) {
                textTemplateCategoryDetailAdapter.notifyItemChanged(i3);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Effect effect;
        Effect effect2;
        TextTemplateCategoryDetailAdapter textTemplateCategoryDetailAdapter;
        SimpleItemAnimator simpleItemAnimator;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.g = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wqx);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(view.getContext(), 4, 1, false);
        gridLayoutManager.setRecycleChildrenOnDetach(true);
        this.h = gridLayoutManager;
        this.k = new C1360500lOn(view.getContext());
        TextTemplateCategoryDetailAdapter textTemplateCategoryDetailAdapter2 = new TextTemplateCategoryDetailAdapter(this.c);
        textTemplateCategoryDetailAdapter2.b = new InterfaceC1360190lOI() { // from class: X.0lOa
            @Override // X.InterfaceC1360190lOI
            public final void LIZ(EffectCategoryModel effectCategoryModel, Effect effect3) {
                int iIndexOf;
                List<Effect> list;
                Intrinsics.checkNotNullParameter(effect3, "effect");
                C1360350lOY c1360350lOY = this.LIZ;
                InterfaceC1360390lOc interfaceC1360390lOc = c1360350lOY.f;
                if (interfaceC1360390lOc != null) {
                    C1360360lOZ c1360360lOZ = c1360350lOY.d;
                    if (c1360360lOZ != null && (list = c1360360lOZ.LIZIZ) != null) {
                        iIndexOf = list.indexOf(effect3);
                    } else {
                        iIndexOf = -1;
                    }
                    interfaceC1360390lOc.LIZJ(new C1355090lG4(iIndexOf, effectCategoryModel, effect3));
                }
            }

            @Override // X.InterfaceC1360190lOI
            public final void LIZIZ(int i, EffectCategoryModel effectCategoryModel, Effect effect3) {
                Intrinsics.checkNotNullParameter(effect3, "effect");
                InterfaceC1360390lOc interfaceC1360390lOc = this.LIZ.f;
                if (interfaceC1360390lOc != null) {
                    interfaceC1360390lOc.LIZIZ(new C1355090lG4(i, effectCategoryModel, effect3));
                }
            }
        };
        this.j = textTemplateCategoryDetailAdapter2;
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.setItemViewCacheSize(5);
            recyclerView.setRecycledViewPool(this.e);
            recyclerView.setHasFixedSize(true);
            recyclerView.setLayoutManager(this.h);
            recyclerView.setAdapter(this.j);
            recyclerView.setImportantForAccessibility(2);
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0QSp
                public final int a;

                {
                    double d;
                    if (CameraUIUnifyV1.LIZ()) {
                        d = 2.0d;
                    } else {
                        d = 4.0d;
                    }
                    this.a = UnitUtils.dp2px(d);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int i = this.a;
                    outRect.left = i;
                    outRect.right = i;
                    outRect.top = i;
                    outRect.bottom = i;
                }
            });
            recyclerView.addOnScrollListener(new ASListenerS0S0001000_29(1));
        }
        C1360360lOZ c1360360lOZ = this.d;
        if (c1360360lOZ != null && (textTemplateCategoryDetailAdapter = this.j) != null) {
            ((ArrayList) textTemplateCategoryDetailAdapter.d).clear();
            List<Effect> list = c1360360lOZ.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1359930lNs((Effect) it.next(), c1360360lOZ.LIZ));
            }
            ((ArrayList) textTemplateCategoryDetailAdapter.d).addAll(arrayList);
            textTemplateCategoryDetailAdapter.notifyDataSetChanged();
        }
        C1355040lFz c1355040lFz = this.c;
        if (c1355040lFz != null && c1355040lFz.LIZIZ != null) {
            if (c1355040lFz != null) {
                effect2 = c1355040lFz.LIZIZ;
            } else {
                effect2 = null;
            }
            vV(effect2);
            C1355040lFz c1355040lFz2 = this.c;
            if (c1355040lFz2 != null) {
                c1355040lFz2.LIZIZ = null;
            }
        }
        C1355040lFz c1355040lFz3 = this.c;
        if (c1355040lFz3 != null && c1355040lFz3.LIZJ != null) {
            if (c1355040lFz3 != null) {
                effect = c1355040lFz3.LIZJ;
            } else {
                effect = null;
            }
            uV(effect);
            C1355040lFz c1355040lFz4 = this.c;
            if (c1355040lFz4 != null) {
                c1355040lFz4.LIZJ = null;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d031e, viewGroup, false);
    }
}
