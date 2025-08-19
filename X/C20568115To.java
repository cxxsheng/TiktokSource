package X;

import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.xigua.AccessibilityUtils;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.shopping.events.ImagePosition;
import com.bytedance.android.shopping.widget.RemoteRoundImageView;
import com.bytedance.android.ui.base.widget.round.RoundFrameLayout;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15To, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20568115To extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public InterfaceC549920Lal b;
    public InterfaceC20567915Tm c;
    public int d;
    public Function2<? super Integer, ? super Integer, Unit> e;
    public final List<AbstractC20568415Tr> a = new ArrayList();
    public final boolean f = C0DS6.LIZ();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((AbstractC20568415Tr) ((ArrayList) this.a).get(i)).LJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C20568315Tq c20568315Tq;
        AbstractC20568415Tr abstractC20568415Tr;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C20568315Tq) && (abstractC20568415Tr = (c20568315Tq = (C20568315Tq) holder).b) != null && !abstractC20568415Tr.a) {
            Function2<? super Integer, ? super Integer, Unit> function2 = c20568315Tq.d;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(abstractC20568415Tr.LJI()), Integer.valueOf(c20568315Tq.c));
            }
            abstractC20568415Tr.a = true;
        }
        if (holder instanceof InterfaceC20567115Te) {
            ((InterfaceC20567115Te) holder).LIZIZ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            if (!this.f) {
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new C20567515Ti(new C15VA(context, null, 0));
            }
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return new C20567515Ti(new C15V9(context2, null, 0));
        }
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        return new C20568315Tq(PluginResourcesKt.inflate(context3, R.layout.__res_0x7f0d0cfe, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C20567515Ti c20567515Ti;
        C20568315Tq c20568315Tq;
        String thumbnail;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int iLJI = ((AbstractC20568415Tr) ((ArrayList) this.a).get(i)).LJI();
        String thumbnail2 = null;
        if (iLJI != 1) {
            if (iLJI == 2 && (holder instanceof C20568315Tq) && (c20568315Tq = (C20568315Tq) holder) != null) {
                AbstractC20568415Tr mediaData = (AbstractC20568415Tr) ((ArrayList) this.a).get(i);
                int i2 = this.d;
                InterfaceC549920Lal interfaceC549920Lal = this.b;
                Function2<? super Integer, ? super Integer, Unit> function2 = this.e;
                Intrinsics.checkNotNullParameter(mediaData, "mediaData");
                c20568315Tq.b = mediaData;
                c20568315Tq.c = i;
                c20568315Tq.d = function2;
                ViewGroup.LayoutParams layoutParams = c20568315Tq.a.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.LayoutParams) && layoutParams != null) {
                    layoutParams.width = i2;
                    layoutParams.height = i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c20568315Tq.a, layoutParams);
                }
                Boolean bool = mediaData.b;
                if (bool != null && bool.booleanValue() && i == 0 && !mediaData.LJIIJ()) {
                    bool.booleanValue();
                    RoundFrameLayout roundFrameLayout = c20568315Tq.e;
                    if (roundFrameLayout != null) {
                        roundFrameLayout.setVisibility(0);
                    }
                    TextView textView = c20568315Tq.f;
                    if (textView != null) {
                        textView.setText("买家秀");
                    }
                    TextView textView2 = c20568315Tq.f;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                } else {
                    RoundFrameLayout roundFrameLayout2 = c20568315Tq.e;
                    if (roundFrameLayout2 != null) {
                        roundFrameLayout2.setVisibility(8);
                    }
                }
                c20568315Tq.a.setCornersRadius(C357840Dtj.LIZIZ(10));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20568315Tq.itemView, new ACListenerS26S0200000_13(c20568315Tq, interfaceC549920Lal, 95));
                RemoteRoundImageView remoteRoundImageView = c20568315Tq.a;
                C1886380z4z c1886380z4z = new C1886380z4z("ec_comment", "comment_itemMediaCell");
                c1886380z4z.recordBizCategory("ec_comment_enable_preconnect", Integer.valueOf(C359080Dvj.LJIIIZ(C359080Dvj.LIZ())));
                ImageExtensionsKt.LJJIIZ(remoteRoundImageView, c1886380z4z);
                RemoteRoundImageView remoteRoundImageView2 = c20568315Tq.a;
                PromotionProductCommentPhotoDTO promotionProductCommentPhotoDTOLIZLLL = mediaData.LIZLLL();
                if (promotionProductCommentPhotoDTOLIZLLL != null) {
                    thumbnail2 = promotionProductCommentPhotoDTOLIZLLL.getThumbnail();
                }
                int i3 = c20568315Tq.a.getLayoutParams().width;
                int i4 = c20568315Tq.a.getLayoutParams().height;
                PromotionProductCommentPhotoDTO promotionProductCommentPhotoDTOLIZLLL2 = mediaData.LIZLLL();
                if (promotionProductCommentPhotoDTOLIZLLL2 == null || (thumbnail = promotionProductCommentPhotoDTOLIZLLL2.getThumbnail()) == null) {
                    thumbnail = "";
                }
                ECFrescoHelper.bindImage(remoteRoundImageView2, thumbnail2, i3, i4, (Bitmap.Config) null, new C331150Crm(CollectionsKt__CollectionsJVMKt.listOf(thumbnail), ImagePosition.COMMENT_PAGE.getValue(), (Function0) null, false, 28));
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context = c20568315Tq.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                AccessibilityUtils.setContentDescriptionWithButtonType(c20568315Tq.a, companion.getString(context, R.string.__res_0x7f1116ca, String.valueOf(i + 1)));
                return;
            }
            return;
        }
        if (!(holder instanceof C20567515Ti) || (c20567515Ti = (C20567515Ti) holder) == null) {
            return;
        }
        AbstractC20568415Tr mediaInfo = (AbstractC20568415Tr) ((ArrayList) this.a).get(i);
        int i5 = this.d;
        InterfaceC549920Lal interfaceC549920Lal2 = this.b;
        Function2<? super Integer, ? super Integer, Unit> function22 = this.e;
        Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
        c20567515Ti.a.LJJJJI(mediaInfo, i, i5, interfaceC549920Lal2, function22);
        InterfaceC20567915Tm interfaceC20567915Tm = this.c;
        if (interfaceC20567915Tm == null) {
            return;
        }
        interfaceC20567915Tm.LIZ(c20567515Ti);
    }
}
