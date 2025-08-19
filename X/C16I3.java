package X;

import Y.ACListenerS2S0301000_4;
import Y.ACListenerS6S0300000_4;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.interest.api.CreatorInfo;
import com.bytedance.ies.ugc.aweme.interest.api.MediaInfo;
import com.bytedance.ies.ugc.aweme.interest.api.PhotoInfo;
import com.bytedance.ies.ugc.aweme.interest.api.PrivilegeInfo;
import com.bytedance.ies.ugc.aweme.interest.api.UrlStruct;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.photodraweeview.ExtensionsKt;
import com.bytedance.photodraweeview.transition.TransitionListener;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16I3, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16I3 extends TransitionPagerAdapter<C16I4> {

    /* renamed from: m, reason: collision with root package name */
    public static final int f4277m = ExtensionsKt.getDp(20);
    public final InterfaceC2159108Re k;
    public List<MediaInfo> l;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 1;
    }

    public C16I3() {
        this(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.l.size();
    }

    public C16I3(InterfaceC2159108Re interfaceC2159108Re) {
        this.k = interfaceC2159108Re;
        this.l = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0240, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C16I4(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean zAreEqual;
        CreatorInfo creator;
        ImageUrlStruct avatar;
        UrlStruct origin;
        List<String> urlList;
        final C16I4 holder = (C16I4) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean zAreEqual2 = false;
        holder.c.setVisibility(0);
        MediaInfo mediaInfo = (MediaInfo) CollectionsKt___CollectionsKt.getOrNull(holder.j.l, i);
        if (mediaInfo != null) {
            PhotoInfo photo = mediaInfo.getPhoto();
            String str = null;
            if (photo != null && (origin = photo.getOrigin()) != null && (urlList = origin.getUrlList()) != null) {
                str = urlList.get(0);
            }
            TransitionPhotoDraweeView transitionPhotoDraweeView = holder.b;
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
            transitionPhotoDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            holder.b.setControllerListener(new BaseControllerListener<Object>() { // from class: X.16I5
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    super.onFinalImageSet(str2, obj, animatable);
                    holder.c.setVisibility(8);
                }
            });
            MediaInfo mediaInfo2 = (MediaInfo) CollectionsKt___CollectionsKt.getOrNull(holder.j.l, i);
            if (mediaInfo2 != null && (creator = mediaInfo2.getCreator()) != null && (avatar = creator.getAvatar()) != null) {
                holder.e.setText(creator.getNickName());
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(HorizonModelHelper.LIZIZ(avatar, false));
                lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
                int i2 = f4277m;
                lightenImageRequestBuilderLoad.resize(i2, i2);
                lightenImageRequestBuilderLoad.LJJIZ = true;
                lightenImageRequestBuilderLoad.into(holder.d);
                lightenImageRequestBuilderLoad.display();
            }
            ImageView ivDelete = holder.f;
            Intrinsics.checkNotNullExpressionValue(ivDelete, "ivDelete");
            PrivilegeInfo privilegeInfo = mediaInfo.getPrivilegeInfo();
            if (privilegeInfo != null) {
                zAreEqual = Intrinsics.areEqual(privilegeInfo.getCanDelete(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            ViewExtentionKt.LIZIZ(ivDelete, zAreEqual);
            ImageView ivDownload = holder.g;
            Intrinsics.checkNotNullExpressionValue(ivDownload, "ivDownload");
            PrivilegeInfo privilegeInfo2 = mediaInfo.getPrivilegeInfo();
            if (privilegeInfo2 != null) {
                zAreEqual2 = Intrinsics.areEqual(privilegeInfo2.getCanDownload(), Boolean.TRUE);
            }
            ViewExtentionKt.LIZIZ(ivDownload, zAreEqual2);
            ImageView ivDelete2 = holder.f;
            Intrinsics.checkNotNullExpressionValue(ivDelete2, "ivDelete");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ivDelete2, new ACListenerS2S0301000_4(i, holder.j, mediaInfo, ivDelete2, 2));
            ImageView ivDownload2 = holder.g;
            Intrinsics.checkNotNullExpressionValue(ivDownload2, "ivDownload");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ivDownload2, new ACListenerS6S0300000_4(ivDownload2, holder.j, mediaInfo, i, 10));
            View authorContainer = holder.h;
            Intrinsics.checkNotNullExpressionValue(authorContainer, "authorContainer");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(authorContainer, new ACListenerS6S0300000_4(authorContainer, holder, mediaInfo, 11));
            holder.getTransitionLayout().addTransitionListener(new TransitionListener() { // from class: X.16I6
                @Override // com.bytedance.photodraweeview.transition.TransitionListener
                public final void onTransitionChanged(int i3, float f) {
                }

                @Override // com.bytedance.photodraweeview.transition.TransitionListener
                public final void onTransitionEnd(int i3) {
                }

                @Override // com.bytedance.photodraweeview.transition.TransitionListener
                public final void onTransitionBegin(int i3) {
                    if (i3 == 2) {
                        View view = holder.i;
                        Intrinsics.checkNotNullExpressionValue(view, "access$getBottomContainer$p(...)");
                        ViewExtensionsKt.makeGone(view);
                    }
                }
            });
        }
    }
}
