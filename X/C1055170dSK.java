package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.bytedance.mt.dataguard.cacheinvalidate.CacheInvalidateBean;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.IDisableCommentStrategy;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.ui.CommentDuxComponent;
import com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dSK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055170dSK extends AbstractC1055280dSV<AbstractC1055640dT5> implements InterfaceC1055120dSF, InterfaceC1056670dUk {
    public final Set<String> f;
    public long g;

    @Override // X.AbstractC1055520dSt
    public final void onDestroy() {
        C1056660dUj.LIZJ(BusinessType.FEED_VIDEO, this);
    }

    @Override // X.AbstractC1055280dSV
    public final void LIZJ() {
        String string;
        JsonElement jsonElement;
        synchronized (C1056660dUj.class) {
            CacheInvalidateBean cacheInvalidateBean = C1056660dUj.LIZJ;
            string = null;
            if (cacheInvalidateBean != null && (jsonElement = cacheInvalidateBean.feedVideoIdData) != null) {
                string = jsonElement.toString();
            }
        }
        LJIIJ(string);
    }

    @Override // X.InterfaceC1055120dSF
    public final boolean RT() {
        Aweme awemeLIZIZ;
        CommentInputParam commentInputParam;
        IDisableCommentStrategy iDisableCommentStrategy;
        VideoControl videoControl;
        CommentInputParam commentInputParam2;
        IDisableCommentStrategy iDisableCommentStrategy2;
        IDisableCommentStrategy iDisableCommentStrategy3;
        CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
        Aweme awemeLIZIZ2 = null;
        strLIZ = null;
        String strLIZ = null;
        if (commentRootLJIIJJI != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
        } else {
            awemeLIZIZ = null;
        }
        if (awemeLIZIZ != null && awemeLIZIZ.isCmtSwt()) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110258).show();
            return true;
        }
        if (CommentEvaluatePageBuildExp.LIZ() && (commentInputParam2 = this.c.h) != null && (iDisableCommentStrategy2 = commentInputParam2.LJII) != null && iDisableCommentStrategy2.LIZIZ()) {
            Context context = this.c.getContext();
            CommentInputParam commentInputParam3 = this.c.h;
            if (commentInputParam3 != null && (iDisableCommentStrategy3 = commentInputParam3.LJII) != null) {
                strLIZ = iDisableCommentStrategy3.LIZ();
            }
            DmtToast.makeNeutralToast(context, strLIZ).show();
            return true;
        }
        CommentRoot<?> commentRootLJIIJJI2 = this.c.LJIIJJI();
        if (commentRootLJIIJJI2 != null) {
            awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJIIJJI2);
        }
        Set<InterfaceC1055770dTI> set = C1055250dSS.LIZ;
        if (awemeLIZIZ2 != null && (videoControl = awemeLIZIZ2.getVideoControl()) != null && videoControl.timerStatus == 0) {
            DmtToast.makeNeutralToast(this.c.getContext(), R.string.__res_0x7f11b732).show();
            return true;
        }
        AbstractC1055640dT5 abstractC1055640dT5 = (AbstractC1055640dT5) this.d;
        if ((abstractC1055640dT5 == null || abstractC1055640dT5.LIZIZ()) && !CommentControlUtil.LJI(this.c.LJIIJJI()) && CommentControlUtil.LIZ(this.c.LJIIJJI()) && ((commentInputParam = this.c.h) == null || (iDisableCommentStrategy = commentInputParam.LJII) == null || !iDisableCommentStrategy.LIZIZ())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1055120dSF
    public final boolean iC0() {
        Aweme awemeLIZIZ;
        if (!NetworkUtils.isNetworkAvailable(this.c.getContext())) {
            UIUtils.displayToast(this.c.getContext(), R.string.network_unavailable);
            return false;
        }
        if (CommentControlUtil.LJI(this.c.LJIIJJI())) {
            CommentControlUtil.LJIIIIZZ(R.string.__res_0x7f111629, this.c.getContext(), this.c.LJIIL().getString(R.string.__res_0x7f1116ba));
            return false;
        }
        if (!CommentControlUtil.LIZ(this.c.LJIIJJI())) {
            CommentControlUtil.LJIIIIZZ(R.string.__res_0x7f11166b, this.c.getContext(), this.c.LJIIL().getString(R.string.__res_0x7f11166a));
            return false;
        }
        if (!isViewValid()) {
            return false;
        }
        CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
        if (commentRootLJIIJJI != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
        } else {
            awemeLIZIZ = null;
        }
        if (rJ0(awemeLIZIZ)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    @Override // X.InterfaceC1055120dSF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean NZ() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1055170dSK.NZ():boolean");
    }

    @Override // X.InterfaceC1055120dSF
    public final boolean Qo0(View view) {
        Aweme awemeLIZIZ;
        if (LJIIIZ(view) && !RT()) {
            CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
            if (commentRootLJIIJJI != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
            } else {
                awemeLIZIZ = null;
            }
            if (!rJ0(awemeLIZIZ) && !C1055250dSS.LIZ(this.c.LJIIJJI(), this.c.getContext())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1055120dSF
    public final boolean YJ(View view) {
        Aweme awemeLIZIZ;
        if (LJIIIZ(view) && isViewValid() && !C1055250dSS.LIZIZ(this.c.getContext()) && !RT()) {
            CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
            if (commentRootLJIIJJI != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
            } else {
                awemeLIZIZ = null;
            }
            if (!rJ0(awemeLIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1055120dSF
    public final boolean rJ0(Aweme aweme) {
        String aid;
        AwemeStatus status;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.isEmpty(aid)) {
            return false;
        }
        Set<String> set = this.f;
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        if (!((HashSet) set).contains(aid2) || aweme == null || (status = aweme.getStatus()) == null || !Intrinsics.areEqual(status.isPrivate, Boolean.FALSE)) {
            return false;
        }
        UIUtils.displayToast(this.c.getContext(), R.string.__res_0x7f11093c);
        return true;
    }

    @Override // X.InterfaceC1055120dSF
    public final boolean Aj(View view) {
        String str;
        if (LJIIIZ(view) && isViewValid() && !RT()) {
            CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
            C1054510dRG c1054510dRGLJIIIZ = this.c.LJIIIZ();
            String str2 = null;
            if (c1054510dRGLJIIIZ != null) {
                str = c1054510dRGLJIIIZ.LIZ;
            } else {
                str = null;
            }
            if (CommentControlUtil.LIZIZ(commentRootLJIIJJI, str)) {
                if (!C1059240dYt.LIZ()) {
                    C1055130dSG c1055130dSG = this.c;
                    if (!c1055130dSG.f) {
                        Context context = c1055130dSG.getContext();
                        CommentRoot<?> commentRootLJIIJJI2 = this.c.LJIIJJI();
                        C1054510dRG c1054510dRGLJIIIZ2 = this.c.LJIIIZ();
                        if (c1054510dRGLJIIIZ2 != null) {
                            str2 = c1054510dRGLJIIIZ2.LIZ;
                        }
                        if (!CommentDuxComponent.LJFF(context, commentRootLJIIJJI2, str2)) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1055120dSF
    public final boolean KB(MentionEditText mentionEditText) {
        Aweme awemeLIZIZ;
        if (LJIIIZ(mentionEditText) && isViewValid() && !NoDoubleClickUtils.isDoubleClick(mentionEditText) && !C1055250dSS.LIZIZ(this.c.getContext())) {
            CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
            Aweme awemeLIZIZ2 = null;
            if (commentRootLJIIJJI != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
            } else {
                awemeLIZIZ = null;
            }
            if (!C1055250dSS.LIZJ(awemeLIZIZ) && !C1055250dSS.LIZ(this.c.LJIIJJI(), this.c.getContext())) {
                CommentRoot<?> commentRootLJIIJJI2 = this.c.LJIIJJI();
                if (commentRootLJIIJJI2 != null) {
                    awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJIIJJI2);
                }
                if (!rJ0(awemeLIZIZ2)) {
                    Context context = this.c.getContext();
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (C10W6.LJIIIZ()) {
                        DmtToast.makeNeutralToast(context, R.string.__res_0x7f111364).show();
                    } else if (!RT()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean LJIIIZ(final View view) throws Resources.NotFoundException {
        String str;
        if (!AccountProxyService.userService().isLogin()) {
            String string = this.c.LJIIL().getString(R.string.__res_0x7f111618);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1055130dSG c1055130dSG = this.c;
            FragmentActivity fragmentActivity = c1055130dSG.b;
            C1054510dRG c1054510dRGLJIIIZ = c1055130dSG.LJIIIZ();
            if (c1054510dRGLJIIIZ == null || (str = c1054510dRGLJIIIZ.LIZ) == null) {
                str = "";
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            c0vss.LIZ.putString("group_id", this.c.LJII());
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(this.c.LJII()));
            AccountProxyService.showLogin(fragmentActivity, str, "click_comment_at", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0dSz
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    final View view2 = view;
                    if (view2 != null) {
                        TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0dTD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                view2.performClick();
                            }
                        }, 500L);
                    }
                }
            });
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1055120dSF
    public final boolean Lk0(View view) {
        Aweme awemeLIZIZ;
        if (LJIIIZ(view) && !RT()) {
            CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
            if (commentRootLJIIJJI != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
            } else {
                awemeLIZIZ = null;
            }
            if (!rJ0(awemeLIZIZ) && !C1055250dSS.LIZIZ(this.c.getContext()) && !C1055250dSS.LIZ(this.c.LJIIJJI(), this.c.getContext())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIJ(String str) {
        List<C086S> list;
        if (this.c.LJII() != null && !TextUtils.isEmpty(str)) {
            CharSequence charSequenceCS = null;
            try {
                list = (List) new Gson().fromJson(str, new TypeToken<List<? extends C086S>>() { // from class: X.087p
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com66.pre.inp14", "chrec15aw", "java/lang/Exception", ProfileManager.VERSION);
                list = null;
            }
            if (!CollectionUtils.isEmpty(list)) {
                Intrinsics.checkNotNull(list);
                for (C086S c086s : list) {
                    if (c086s != null && !TextUtils.isEmpty(c086s.LIZ())) {
                        ((HashSet) this.f).add(c086s.LIZ());
                    }
                }
            }
            if (!TextUtils.isEmpty(this.c.LJII())) {
                if (((HashSet) this.f).contains(this.c.LJII())) {
                    String strLJII = this.c.LJII();
                    if (strLJII == null) {
                        strLJII = "";
                    }
                    AbstractC1055640dT5 abstractC1055640dT5 = (AbstractC1055640dT5) this.d;
                    if (abstractC1055640dT5 != null) {
                        abstractC1055640dT5.LIZ(strLJII);
                    }
                    C1055130dSG c1055130dSG = this.c;
                    InterfaceC1055490dSq interfaceC1055490dSq = c1055130dSG.x;
                    if (interfaceC1055490dSq != null) {
                        InterfaceC1055630dT4 interfaceC1055630dT4 = c1055130dSG.A;
                        if (interfaceC1055630dT4 != null) {
                            charSequenceCS = interfaceC1055630dT4.CS();
                        }
                        interfaceC1055490dSq.DY(charSequenceCS);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1056670dUk
    public final void LLJJJJJIL(BusinessType businessType, String str) {
        if (str != null) {
            LJIIJ(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1055170dSK(C1055130dSG managerContext, String tag) {
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f = new HashSet();
        LJIIIIZZ(InterfaceC1055120dSF.class, this);
        managerContext.B = this;
        C1056660dUj.LIZIZ(BusinessType.FEED_VIDEO, this);
    }
}
