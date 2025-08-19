package X;

import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.voavhs.head.ScrollMoreText;
import com.bytedance.android.shopping.anchorv4.voavhs.head.more.AnchorV4LoadMoreRecyclerView;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0CdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322170CdI {
    public static final C0CSO LJFF = new Object() { // from class: X.0CSO
    };
    public static AnchorV4LoadMoreRecyclerView LJI;
    public final View LIZ;
    public final InterfaceC321340Cbx LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public AnchorV4LoadMoreRecyclerView LJ;

    public C322170CdI(View headView, InterfaceC321340Cbx interfaceC321340Cbx) {
        Intrinsics.checkNotNullParameter(headView, "headView");
        this.LIZ = headView;
        this.LIZIZ = interfaceC321340Cbx;
    }

    public final AnchorV4LoadMoreRecyclerView LIZ(final ScrollMoreText scrollMoreText, final boolean z) {
        Intrinsics.checkNotNullParameter(scrollMoreText, "scrollMoreText");
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AnchorV4LoadMoreRecyclerView anchorV4LoadMoreRecyclerView = new AnchorV4LoadMoreRecyclerView(context, null, 0);
        LJI = anchorV4LoadMoreRecyclerView;
        anchorV4LoadMoreRecyclerView.setScrollState(z);
        final View view = this.LIZ;
        final InterfaceC321340Cbx interfaceC321340Cbx = this.LIZIZ;
        anchorV4LoadMoreRecyclerView.setAdapter(new RecyclerView.Adapter<C322290CdU>(view, scrollMoreText, interfaceC321340Cbx) { // from class: X.0CdJ
            public final View a;
            public final ScrollMoreText b;
            public final InterfaceC321340Cbx c;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return 2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                return i == 0 ? 0 : 1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                String id;
                InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL;
                InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL2;
                InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL3;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (holder instanceof C322270CdS) {
                    Action action = this.b.getAction();
                    if (action != null) {
                        id = action.getId();
                    } else {
                        id = null;
                    }
                    if (Intrinsics.areEqual(id, "action_find_same_goods")) {
                        InterfaceC321340Cbx interfaceC321340Cbx2 = this.c;
                        if (interfaceC321340Cbx2 != null && (interfaceC321930CcuLJIILJJIL3 = interfaceC321340Cbx2.LJIILJJIL()) != null) {
                            interfaceC321930CcuLJIILJJIL3.LJJIL(2, null, this.b.getFindSameType());
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.areEqual(id, "action_head_view_open_store_page")) {
                        InterfaceC321340Cbx interfaceC321340Cbx3 = this.c;
                        if (interfaceC321340Cbx3 == null || (interfaceC321930CcuLJIILJJIL2 = interfaceC321340Cbx3.LJIILJJIL()) == null) {
                            return;
                        }
                        interfaceC321930CcuLJIILJJIL2.LJJIJL();
                        return;
                    }
                    InterfaceC321340Cbx interfaceC321340Cbx4 = this.c;
                    if (interfaceC321340Cbx4 == null || (interfaceC321930CcuLJIILJJIL = interfaceC321340Cbx4.LJIILJJIL()) == null) {
                        return;
                    }
                    interfaceC321930CcuLJIILJJIL.LJJIL(2, null, this.b.getFindSameType());
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                int iLIZIZ;
                ECUrlModel remote;
                ECUrlModel remote2;
                int iLIZIZ2;
                ECUrlModel remote3;
                int iLIZIZ3;
                ECUrlModel remote4;
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(parent, "parent");
                ECUrlModel remote5 = null;
                if (i == 0) {
                    Context context2 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    final View viewInflate = PluginResourcesKt.inflate(context2, R.layout.__res_0x7f0d0cc8, parent, false);
                    if (this.a.getParent() != null) {
                        ViewParent parent2 = this.a.getParent();
                        if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.a);
                        }
                    }
                    ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.koj)).addView(this.a);
                    return new C322290CdU(viewInflate) { // from class: X.0CdT
                        public final View a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewInflate);
                            Intrinsics.checkNotNullParameter(viewInflate, "headViewHolder");
                            this.a = viewInflate;
                        }
                    };
                }
                Context context3 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                final View viewInflate2 = PluginResourcesKt.inflate(context3, R.layout.__res_0x7f0d0cd3, parent, false);
                final View view2 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) ViewKt.getChildren(viewInflate2));
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    int iLIZIZ4 = -2;
                    if (layoutParams != null) {
                        ImageModel icon = this.b.getIcon();
                        if (icon != null && (remote4 = icon.getRemote()) != null) {
                            iLIZIZ3 = C357840Dtj.LIZIZ(Integer.valueOf(remote4.getWidth()));
                        } else {
                            iLIZIZ3 = -2;
                        }
                        layoutParams.width = iLIZIZ3;
                    }
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (layoutParams2 != null) {
                        ImageModel icon2 = this.b.getIcon();
                        if (icon2 != null && (remote3 = icon2.getRemote()) != null) {
                            iLIZIZ2 = C357840Dtj.LIZIZ(Integer.valueOf(remote3.getHeight()));
                        } else {
                            iLIZIZ2 = -2;
                        }
                        layoutParams2.height = iLIZIZ2;
                    }
                    ImageModel icon3 = this.b.getIcon();
                    if (icon3 != null) {
                        remote5 = icon3.getRemote();
                    }
                    ImageModel icon4 = this.b.getIcon();
                    if (icon4 != null && (remote2 = icon4.getRemote()) != null) {
                        iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(remote2.getWidth()));
                    } else {
                        iLIZIZ = -2;
                    }
                    ImageModel icon5 = this.b.getIcon();
                    if (icon5 != null && (remote = icon5.getRemote()) != null) {
                        iLIZIZ4 = C357840Dtj.LIZIZ(Integer.valueOf(remote.getHeight()));
                    }
                    ECFrescoHelper.loadBitmapSynchronized(remote5, iLIZIZ, iLIZIZ4, new ECFrescoHelper.ConsumerC() { // from class: X.08ZM
                        @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
                        public final void accept(Object obj) {
                            final Bitmap bitmap = (Bitmap) obj;
                            final View view3 = viewInflate2;
                            final View view4 = view2;
                            TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.05ay
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    view4.setBackground(new BitmapDrawable(view3.getContext().getResources(), bitmap));
                                }
                            });
                        }
                    });
                }
                return new C322290CdU(viewInflate2) { // from class: X.0CdS
                    public final View a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewInflate2);
                        Intrinsics.checkNotNullParameter(viewInflate2, "loadMoreView");
                        this.a = viewInflate2;
                    }
                };
            }

            {
                Intrinsics.checkNotNullParameter(view, "headView");
                Intrinsics.checkNotNullParameter(scrollMoreText, "scrollMoreText");
                this.a = view;
                this.b = scrollMoreText;
                this.c = interfaceC321340Cbx;
            }
        });
        final Context context2 = anchorV4LoadMoreRecyclerView.getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context2) { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.more.AnchorV4LoadMoreUtil$getLoadMoreLayout$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return z;
            }
        };
        linearLayoutManager.setOrientation(0);
        anchorV4LoadMoreRecyclerView.setLayoutManager(linearLayoutManager);
        anchorV4LoadMoreRecyclerView.setScrollToEndCallback(new ALambdaS281S0300000_7(anchorV4LoadMoreRecyclerView, this, scrollMoreText, 21));
        anchorV4LoadMoreRecyclerView.addOnScrollListener(new ASListenerS3S0100000_7(this, 13));
        this.LJ = anchorV4LoadMoreRecyclerView;
        return anchorV4LoadMoreRecyclerView;
    }
}
