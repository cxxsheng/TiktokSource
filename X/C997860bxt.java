package X;

import Y.ACListenerS19S0200000_6;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997860bxt extends AbstractC992160boh {
    public DuxTextView n;
    public DuxTextView o;
    public AbstractC997870bxu p;
    public DuxTextView q;
    public SmartImageView r;

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC992160boh
    public final void LJIJ() {
        super.LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C997860bxt(InterfaceC997190bwo videoContext) {
        super(videoContext);
        Intrinsics.checkNotNullParameter(videoContext, "videoContext");
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxk);
        this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r0i);
        this.p = (AbstractC997870bxu) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rz8);
        this.q = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_name);
        this.r = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cv6);
    }

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        UrlModel avatarThumb;
        User author;
        Aweme aweme;
        User author2;
        DuxTextView duxTextView;
        Aweme aweme2;
        Aweme aweme3;
        User author3;
        Aweme aweme4;
        NearbyVideoAttribute nearbyVideoAttribute;
        List<NearbyVideoAttribute.NearbyTags> list;
        NearbyVideoAttribute.NearbyTags nearbyTags;
        String str;
        int i;
        Aweme aweme5;
        Intrinsics.checkNotNullParameter(model, "model");
        DuxTextView duxTextView2 = this.n;
        Aweme aweme6 = null;
        if (duxTextView2 != null) {
            NearbyC2CardData nearbyC2CardData = this.f;
            if (nearbyC2CardData != null && (aweme5 = nearbyC2CardData.getAweme()) != null) {
                str = aweme5.previewTitle;
            } else {
                str = null;
            }
            duxTextView2.setText(str);
            CharSequence text = duxTextView2.getText();
            if (text != null && text.length() != 0) {
                i = 0;
            } else {
                i = 8;
            }
            duxTextView2.setVisibility(i);
        }
        DuxTextView duxTextView3 = this.o;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(8);
        }
        NearbyC2CardData nearbyC2CardData2 = this.f;
        if (nearbyC2CardData2 != null && (aweme4 = nearbyC2CardData2.getAweme()) != null && (nearbyVideoAttribute = aweme4.nearbyVideoAttribute) != null && (list = nearbyVideoAttribute.nearbyTags) != null && (nearbyTags = list.get(0)) != null && StringUtilsKt.isNonNullOrEmpty(nearbyTags.a)) {
            DuxTextView duxTextView4 = this.o;
            if (duxTextView4 != null) {
                duxTextView4.setText(nearbyTags.a);
            }
            DuxTextView duxTextView5 = this.o;
            if (duxTextView5 != null) {
                duxTextView5.setVisibility(0);
            }
        }
        NearbyC2CardData nearbyC2CardData3 = this.f;
        if (nearbyC2CardData3 != null && (aweme3 = nearbyC2CardData3.getAweme()) != null && (author3 = aweme3.getAuthor()) != null) {
            avatarThumb = author3.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
        lightenImageRequestBuilderLoad.into(this.r);
        lightenImageRequestBuilderLoad.callerId("nearby_c2_avatar");
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad.display();
        NearbyC2CardData nearbyC2CardData4 = this.f;
        if (nearbyC2CardData4 != null && (aweme2 = nearbyC2CardData4.getAweme()) != null) {
            author = aweme2.getAuthor();
        } else {
            author = null;
        }
        if (author == null) {
            DuxTextView duxTextView6 = this.q;
            if (duxTextView6 != null) {
                duxTextView6.setText("");
            }
        } else {
            NearbyC2CardData nearbyC2CardData5 = this.f;
            if (nearbyC2CardData5 != null && (aweme = nearbyC2CardData5.getAweme()) != null && (author2 = aweme.getAuthor()) != null && (duxTextView = this.q) != null) {
                duxTextView.setText(UserNameUtils.LIZIZ(author2, ""));
            }
        }
        AbstractC997870bxu abstractC997870bxu = this.p;
        if (abstractC997870bxu != null) {
            NearbyC2CardData nearbyC2CardData6 = this.f;
            if (nearbyC2CardData6 != null) {
                aweme6 = nearbyC2CardData6.getAweme();
            }
            abstractC997870bxu.LIZIZ(aweme6, this.c.getPageType());
        }
        AbstractC997870bxu abstractC997870bxu2 = this.p;
        if (abstractC997870bxu2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abstractC997870bxu2, new ACListenerS19S0200000_6(abstractC997870bxu2, this, 77));
        }
    }
}
