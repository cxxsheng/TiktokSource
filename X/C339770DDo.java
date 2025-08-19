package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339770DDo extends JediSimpleViewHolder<C0DCT<C339780DDp>> implements InterfaceC340530DGm {
    public final ProductFeedAdapter a;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C0DCT<C339780DDp> c0dct) {
        C08OZ c08oz;
        AnchorV3Param anchorV3ParamAl1;
        C0DCT<C339780DDp> item = c0dct;
        Intrinsics.checkNotNullParameter(item, "item");
        C339780DDp c339780DDp = item.LIZIZ;
        if (c339780DDp != null) {
            View view = this.itemView;
            if ((view instanceof C08OZ) && (c08oz = (C08OZ) view) != null) {
                ProductFeedAdapter adapter = this.a;
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                if (adapter.H) {
                    ProductFeedViewModel productFeedViewModel = c339780DDp.LIZ;
                    if (productFeedViewModel != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null) {
                        C0E5M c0e5m = C0E5M.LIZ;
                        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                        if (interfaceC338530D8u != null) {
                            interfaceC338530D8u.LIZ("guess_u_like_render_end");
                        }
                        InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                        if (interfaceC338530D8u2 != null) {
                            interfaceC338530D8u2.LIZIZ("find_similar", "guess_u_like_type");
                        }
                        if (!adapter.G) {
                            InterfaceC338530D8u interfaceC338530D8u3 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                            if (interfaceC338530D8u3 != null) {
                                interfaceC338530D8u3.LIZ("render_end");
                            }
                            InterfaceC338530D8u interfaceC338530D8u4 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                            if (interfaceC338530D8u4 != null) {
                                interfaceC338530D8u4.report();
                            }
                        }
                    }
                    adapter.H = false;
                }
                FrameLayout frameLayout = c08oz.b;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C339770DDo(Context context, ProductFeedAdapter adapter) {
        super(new C08OZ(context, adapter.f7110t));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
    }

    @Override // X.InterfaceC340530DGm
    public final void LLLLIIIILLL(float f, boolean z) {
        C08OZ c08oz;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ProductFeedFindMoreSimilarHolder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("factor = ");
        sb.append(f);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (C0DCA.LIZ() && z) {
            if (f > 0.0f) {
                View view = this.itemView;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            View view2 = this.itemView;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(0);
            return;
        }
        View view3 = this.itemView;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.itemView;
        if (!(view4 instanceof C08OZ) || (c08oz = (C08OZ) view4) == null) {
            return;
        }
        float f2 = 1 - f;
        FrameLayout frameLayout = c08oz.b;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setAlpha(f2);
    }
}
