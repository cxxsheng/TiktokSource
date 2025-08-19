package X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.SurveyInfo;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046860dEv extends AbstractC1038810d1w {
    public final C1047690dGG LIZ;
    public final SurveyInfo LIZIZ;
    public final String LIZJ;
    public final Aweme LIZLLL;
    public final int LJ;
    public BulletContainerView LJFF;
    public final CommentColorViewModel LJI;
    public final C1042730d8G LJII;

    @Override // X.AbstractC1038810d1w
    public final void LJ() {
    }

    @Override // X.AbstractC1038810d1w
    public final void LJFF() {
    }

    @Override // X.AbstractC1038810d1w
    public final void LJI() {
    }

    @Override // X.AbstractC1038810d1w
    public final int LIZJ() {
        return this.LJ;
    }

    @Override // X.AbstractC1038810d1w
    public final void LJII() {
        EventCenter.unregisterJsEventSubscriber("close", this.LJII);
    }

    @Override // X.AbstractC1038810d1w
    public final boolean LIZIZ() {
        Boolean boolValueOf;
        VideoCommentPageParam videoCommentPageParam = this.LIZ.h;
        if (videoCommentPageParam != null) {
            boolValueOf = Boolean.valueOf(videoCommentPageParam.isSlidesDetail());
        } else {
            boolValueOf = null;
        }
        Intrinsics.checkNotNull(boolValueOf);
        return !boolValueOf.booleanValue();
    }

    @Override // X.AbstractC1038810d1w
    public final ViewGroup LIZLLL() {
        View viewInflate = View.inflate(this.LIZ.b, R.layout.__res_0x7f0d04bc, null);
        if (!(viewInflate instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) viewInflate;
    }

    @Override // X.AbstractC1038810d1w
    public final void LIZ(C1047690dGG c1047690dGG, ViewGroup viewGroup) {
        String strName;
        User author;
        String aid;
        CommentColorMode commentColorModeYk1;
        if (this.LJFF == null) {
            this.LJFF = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zkj);
            SurveyInfo surveyInfo = this.LIZIZ;
            if (surveyInfo != null && !TextUtils.isEmpty(surveyInfo.getLynxUri()) && !TextUtils.isEmpty(surveyInfo.getSurveyDetail()) && this.LJFF != null) {
                String surveyDetail = surveyInfo.getSurveyDetail();
                String str = "";
                if (surveyDetail == null) {
                    surveyDetail = "";
                }
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                LynxInitDataWrapper lynxInitDataWrapperFromString = LynxInitDataWrapper.Companion.fromString(surveyDetail);
                CommentColorViewModel commentColorViewModel = this.LJI;
                if (commentColorViewModel != null && (commentColorModeYk1 = commentColorViewModel.Yk1()) != null) {
                    strName = commentColorModeYk1.name();
                } else {
                    strName = null;
                }
                lynxInitDataWrapperFromString.put("android_color_mode", strName);
                String str2 = this.LIZJ;
                if (str2 == null) {
                    str2 = "";
                }
                lynxInitDataWrapperFromString.put("enter_from", str2);
                Aweme aweme = this.LIZLLL;
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    str = aid;
                }
                lynxInitDataWrapperFromString.put("aweme_id", str);
                Aweme aweme2 = this.LIZLLL;
                if (aweme2 != null) {
                    author = aweme2.getAuthor();
                } else {
                    author = null;
                }
                lynxInitDataWrapperFromString.put("is_author", Boolean.valueOf(C10W6.LJIL(author)));
                contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapperFromString);
                String lynxUri = surveyInfo.getLynxUri();
                Intrinsics.checkNotNull(lynxUri);
                BulletContainerView bulletContainerView = this.LJFF;
                Intrinsics.checkNotNull(bulletContainerView);
                bulletContainerView.loadUri(BulletUriBuilder.oldToNew(lynxUri), null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0dEw
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        EventCenter.registerJsEventSubscriber("close", this.a.LJII);
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0d8G] */
    public C1046860dEv(C1047690dGG cmtContext, SurveyInfo surveyInfo, String str, Aweme aweme) {
        super(cmtContext);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        this.LIZ = cmtContext;
        this.LIZIZ = surveyInfo;
        this.LIZJ = str;
        this.LIZLLL = aweme;
        this.LJ = 102;
        this.LJI = C1041280d5v.LIZIZ(cmtContext.b);
        this.LJII = new JsEventSubscriber() { // from class: X.0d8G
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Fragment fragment = this.a.LIZ.e;
                if (fragment != null) {
                    Intrinsics.checkNotNull(fragment);
                    InterfaceC1038860d21 interfaceC1038860d21 = (InterfaceC1038860d21) C1056400dUJ.LIZ(InterfaceC1038860d21.class, fragment);
                    if (interfaceC1038860d21 != null) {
                        interfaceC1038860d21.HR0(C1046860dEv.class);
                    }
                }
            }
        };
    }
}
