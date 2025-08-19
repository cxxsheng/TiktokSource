package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1DXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261551DXa extends AbstractC1328450kZ6 {
    public final String B;
    public final InterfaceC1477705jg C;
    public final InterfaceC869940Xxl<AbstractC874340YBp> D;
    public boolean E;
    public final boolean F;
    public boolean G;

    public final void LLLZIL() {
        C1334180kiL c1334180kiL = this.n;
        if (c1334180kiL != null) {
            C0XKT c0xkt = C0XKT.LIZ;
            View view = c1334180kiL.itemView;
            c0xkt.getClass();
            if (view != null) {
                View view2 = view;
                while (true) {
                    Object parent = view2.getParent();
                    if (parent != null) {
                        if (!(parent instanceof View)) {
                            Rect rect = C0XKT.LIZIZ;
                            rect.setEmpty();
                            if (view.getGlobalVisibleRect(rect)) {
                                InterfaceC1512505pI interfaceC1512505pI = this.o;
                                if (interfaceC1512505pI instanceof InterfaceC1334200kiN) {
                                    Intrinsics.checkNotNull(interfaceC1512505pI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter.ILoadMoreWithSource");
                                    ((InterfaceC1334200kiN) interfaceC1512505pI).loadMore(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        view2 = (View) parent;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        return super.onCreateFooterViewHolder(viewGroup);
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        InterfaceC869940Xxl<AbstractC874340YBp> interfaceC869940Xxl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (this.E && holder.getItemViewType() == 0 && (interfaceC869940Xxl = this.D) != null) {
            interfaceC869940Xxl.LJFF(holder);
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2914, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1DXW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.B, this.C);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /* JADX WARN: Type inference failed for: r0v63 */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ?? r0;
        C1DXW c1dxw;
        SmartImageView smartImageView;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        User author;
        long diggCount;
        AwemeStatistics statistics;
        DmtTextView dmtTextView3;
        List<T> list = this.mItems;
        if (list != 0 && i >= 0 && i < list.size()) {
            r0 = (Aweme) this.mItems.get(i);
        } else {
            r0 = 0;
        }
        if ((viewHolder instanceof C1DXW) && (c1dxw = (C1DXW) viewHolder) != null) {
            boolean z = this.E;
            boolean z2 = this.F;
            if (r0 != 0) {
                c1dxw.a = r0;
                c1dxw.k = Boolean.valueOf(z2);
                if (z) {
                    c1dxw.p2();
                    if (!((HashSet) C1DY8.LIZ().LIZIZ).contains(r0.getAid())) {
                        ((HashSet) C1DY8.LIZ().LIZIZ).add(r0.getAid());
                        C0XKT c0xkt = C0XKT.LIZ;
                        Context context = c1dxw.n;
                        c0xkt.getClass();
                        if (C1DY8.LIZ().LIZJ && r0.getStarRecommendTag() != null) {
                            FeedRawAdLogServiceImpl.LJLLI().LJJL(context, r0.getAdOrderId());
                        }
                    }
                }
                c1dxw.b.setForeground(c1dxw.h.getContext().getDrawable(R.drawable.__res_0x7f084c9b));
                c1dxw.b.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                if (c1dxw.a != 0) {
                    C1DY6 c1dy6 = c1dxw.p;
                    if (c1dy6 != null) {
                        dmtTextView3 = (DmtTextView) c1dy6.LIZ(R.id._3gk_res_0x7f0abf60);
                    } else {
                        dmtTextView3 = null;
                    }
                    c1dxw.q = dmtTextView3;
                    Aweme aweme = (Aweme) c1dxw.a;
                    if (aweme != null && aweme.isTop()) {
                        DmtTextView dmtTextView4 = c1dxw.q;
                        if (dmtTextView4 != null) {
                            dmtTextView4.setVisibility(0);
                        }
                    } else {
                        DmtTextView dmtTextView5 = c1dxw.q;
                        if (dmtTextView5 != null) {
                            dmtTextView5.setVisibility(8);
                        }
                    }
                }
                if (c1dxw.a != 0) {
                    C1DY6 c1dy62 = c1dxw.r;
                    if (c1dy62 != null) {
                        smartImageView = (SmartImageView) c1dy62.LIZ(R.id.ns__res_0x7f0a5c81);
                    } else {
                        smartImageView = null;
                    }
                    c1dxw.s = smartImageView;
                    C1DY6 c1dy63 = c1dxw.r;
                    if (c1dy63 != null) {
                        dmtTextView = (DmtTextView) c1dy63.LIZ(R.id.tv_user_name);
                    } else {
                        dmtTextView = null;
                    }
                    c1dxw.f4717t = dmtTextView;
                    C1DY6 c1dy64 = c1dxw.r;
                    if (c1dy64 != null) {
                        dmtTextView2 = (DmtTextView) c1dy64.LIZ(R.id._15j_res_0x7f0ab6b6);
                    } else {
                        dmtTextView2 = null;
                    }
                    c1dxw.u = dmtTextView2;
                    Aweme aweme2 = (Aweme) c1dxw.a;
                    if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                        UrlModel avatarThumb = author.getAvatarThumb();
                        SmartImageView smartImageView2 = c1dxw.s;
                        String str = c1dxw.i;
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                        lightenImageRequestBuilderLoad.into(smartImageView2);
                        lightenImageRequestBuilderLoad.callerId(str);
                        lightenImageRequestBuilderLoad.display();
                        DmtTextView dmtTextView6 = c1dxw.f4717t;
                        if (dmtTextView6 != null) {
                            dmtTextView6.setText(author.getNickname());
                        }
                        Aweme aweme3 = (Aweme) c1dxw.a;
                        if (aweme3 != null && (statistics = aweme3.getStatistics()) != null) {
                            diggCount = statistics.getDiggCount();
                        } else {
                            diggCount = 0;
                        }
                        String strLIZ = C1HGI.LIZ(diggCount);
                        if (LargeFontModeService.LIZ().inFeatureListExperimentGroups() || C10HS.LIZ()) {
                            Intrinsics.checkNotNull(strLIZ);
                            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null)) {
                                Intrinsics.checkNotNull(strLIZ);
                                strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
                            }
                        }
                        Intrinsics.checkNotNull(strLIZ, "null cannot be cast to non-null type kotlin.String");
                        DmtTextView dmtTextView7 = c1dxw.u;
                        if (dmtTextView7 != null) {
                            dmtTextView7.setText(strLIZ);
                        }
                        SmartImageView smartImageView3 = c1dxw.s;
                        if (smartImageView3 != null) {
                            smartImageView3.setVisibility(0);
                        }
                        DmtTextView dmtTextView8 = c1dxw.f4717t;
                        if (dmtTextView8 != null) {
                            dmtTextView8.setVisibility(0);
                        }
                        DmtTextView dmtTextView9 = c1dxw.u;
                        if (dmtTextView9 != null) {
                            dmtTextView9.setVisibility(0);
                        }
                    }
                }
            }
        }
    }

    public C2261551DXa(FragmentActivity fragmentActivity, boolean z, InterfaceC1477705jg interfaceC1477705jg, InterfaceC869940Xxl<AbstractC874340YBp> interfaceC869940Xxl, String uid, String suid) {
        String str;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(suid, "suid");
        this.E = true;
        this.G = true;
        this.F = z;
        this.C = interfaceC1477705jg;
        this.D = interfaceC869940Xxl;
        if (z) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        this.B = str;
    }
}
