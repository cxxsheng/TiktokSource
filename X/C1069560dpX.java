package X;

import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dpX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1069560dpX extends RecyclerView.ViewHolder {
    public final Context a;
    public final View b;
    public final C1069570dpY c;
    public IMContact d;
    public ActiveStatusViewHolderHolder e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1069560dpX(Context context, View view, C1069570dpY adapter) {
        super(view);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = context;
        this.b = view;
        this.c = adapter;
        this.f = (UIUtils.getScreenWidth(ApplicationHolder.getApplication()) - ((int) UIUtils.dip2Px(ApplicationHolder.getApplication(), 348.0f))) / 4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS61S0100000_24(this, 101));
    }

    public void h2(IMContact contact, boolean z, boolean z2) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.d = contact;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.si5)).setText(contact.getDisplayName());
        IMProxy.get().getGroupService().LJJJJIZL((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.afn), contact);
        C555440Ljf c555440Ljf = new C555440Ljf((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.afn));
        c555440Ljf.LIZ("cause_IMPublishShareAvatarViewHolder");
        c555440Ljf.LIZ.setUrlModel(contact.getDisplayAvatar());
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        if (this.e == null) {
            Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
            this.e = C396430FZm.LIZ().LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.mit), UserActiveFetchScene.LONG_PRESS_PULL, this.a);
        }
        ActiveStatusViewHolderHolder activeStatusViewHolderHolder = this.e;
        if (activeStatusViewHolderHolder != null) {
            activeStatusViewHolderHolder.LIZ(this.d, null);
        }
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (z2) {
            i = 0;
        } else {
            i = this.f / 2;
        }
        if (z) {
            i2 = 0;
        } else {
            i2 = this.f / 2;
        }
        marginLayoutParams.setMargins(i, 0, i2, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, marginLayoutParams);
    }
}
