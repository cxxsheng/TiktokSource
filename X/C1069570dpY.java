package X;

import Y.ACListenerS11S0400000_16;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.share.publish.MoreIconData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dpY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069570dpY extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int h = 0;
    public final Context a;
    public final SharePackage b;
    public final Activity c;
    public final Function0<Unit> d;
    public List<? extends IMContact> e;
    public List<InterfaceC1094210eTI> f;
    public final List<IMContact> g;

    public final int LLLLIL() {
        if ((!this.e.isEmpty()) && (!this.f.isEmpty())) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size() + this.f.size() + LLLLIL();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < this.f.size()) {
            return 3;
        }
        if (i < this.f.size() + LLLLIL()) {
            return 4;
        }
        if (this.e.get((i - this.f.size()) - LLLLIL()) instanceof MoreIconData) {
            return 2;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1bd8, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.03lq
                        public final View a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                            this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.afn);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.si5);
                            View itemView = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        }
                    };
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1bda, parent, false);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.setBackgroundResource(R.drawable.im_screenshot_click_bg);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C1069580dpZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1bdb, parent, false);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.setBackgroundResource(R.drawable.im_screenshot_click_bg);
            final Context context = this.a;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new C1069560dpX(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this) { // from class: X.05Pw
                @Override // X.C1069560dpX
                public final void h2(IMContact contact, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(contact, "contact");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "view");
                    Intrinsics.checkNotNullParameter(this, "adapter");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, new ACListenerS40S0100000_2(this, 2917));
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1bda, parent, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4.setBackgroundResource(R.drawable.im_screenshot_click_bg);
        Context context2 = this.a;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        return new C1069560dpX(context2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C1069560dpX c1069560dpX;
        boolean z;
        C1069580dpZ c1069580dpZ;
        boolean z2;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        boolean z3 = false;
        boolean z4 = true;
        if (itemViewType != 1 && itemViewType != 2) {
            if (itemViewType == 3 && (holder instanceof C1069580dpZ) && (c1069580dpZ = (C1069580dpZ) holder) != null) {
                InterfaceC1094210eTI channel = this.f.get(i);
                SharePackage sharePackage = this.b;
                Activity activity = this.c;
                if (getItemCount() - 1 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i != 0) {
                    z4 = false;
                }
                Function0<Unit> closeDialog = this.d;
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(closeDialog, "closeDialog");
                ImageView imageView = c1069580dpZ.b;
                if (imageView != null) {
                    imageView.setImageResource(channel.LJIIJ());
                }
                DmtTextView dmtTextView = c1069580dpZ.c;
                if (dmtTextView != null) {
                    dmtTextView.setText(channel.label());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1069580dpZ.a, new ACListenerS11S0400000_16(channel, sharePackage, activity, closeDialog, 2));
                ViewGroup.LayoutParams layoutParams = c1069580dpZ.a.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (z4) {
                    i2 = 0;
                } else {
                    i2 = c1069580dpZ.d / 2;
                }
                if (z2) {
                    i3 = 0;
                } else {
                    i3 = c1069580dpZ.d / 2;
                }
                marginLayoutParams.setMargins(i2, 0, i3, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1069580dpZ.a, marginLayoutParams);
                return;
            }
            return;
        }
        if (!(holder instanceof C1069560dpX) || (c1069560dpX = (C1069560dpX) holder) == null) {
            return;
        }
        IMContact iMContact = this.e.get((i - this.f.size()) - LLLLIL());
        if (getItemCount() - 1 == i) {
            z = true;
        } else {
            z = false;
        }
        if (i == 0) {
            z3 = true;
        }
        c1069560dpX.h2(iMContact, z, z3);
    }

    public C1069570dpY(Context context, SharePackage sharePackage, Activity activity, Function0<Unit> closeDialog) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(closeDialog, "closeDialog");
        this.a = context;
        this.b = sharePackage;
        this.c = activity;
        this.d = closeDialog;
        this.e = CollectionsKt__CollectionsKt.emptyList();
        this.f = CollectionsKt___CollectionsKt.toMutableList((Collection) ShareServiceImpl.LIZIZ().getPublishChannelList(activity, sharePackage));
        this.g = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsKt.emptyList());
    }
}
