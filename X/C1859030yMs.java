package X;

import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.business.b2c.libra.B2CLibraConfigUtils;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSingleAIDoubleSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupAutoRemoveExpiredVipTextSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupOwnerActiveGuideDaySetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSceneSayHelloExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveStatusConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveAdvancedNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RecommendGroupInviteCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.live.IMSongGroupLiveHintManager;
import com.ss.android.ugc.aweme.im.sdk.live.IMSongGroupLiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.live.model.LiveGroupData;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionRedDotViewStub;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.ReadStateSessionHint;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.session.SessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.ActiveType;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.servicechat.ServiceChatManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1859030yMs extends C1859020yMr {
    public final ImageView G;
    public final FrameLayout H;
    public final DmtTextView I;

    /* renamed from: J, reason: collision with root package name */
    public final ViewStub f3829J;
    public ImageView K;
    public final SessionListUserActiveViewModel L;
    public final AObjectS173S0100000_36 M;
    public Pair<Boolean, String> N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f3830O;
    public final int P;
    public final int Q;
    public final SessionListMsgReadStateViewModel R;
    public final AObjectS173S0100000_36 S;
    public final IMSongGroupLiveViewModel T;
    public final AObjectS173S0100000_36 U;
    public final FrameLayout V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public final String f3831X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f3832Y;

    public final Conversation G2() {
        return C1723450uqC.LIZ().LJII(this.y.LJIIZILJ());
    }

    public final ImageView F2() {
        ViewStub viewStub;
        if (this.K == null && (viewStub = this.f3829J) != null) {
            this.K = (ImageView) viewStub.inflate();
        }
        return this.K;
    }

    @Override // X.C1859020yMr
    public final void detachView() {
        super.detachView();
        this.f3830O = false;
        this.L.Zk1().removeObserver(this.M);
        ((LiveData) this.T.c.getValue()).removeObserver(this.U);
        this.R.h.removeObserver(this.S);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void C2() {
        /*
            r7 = this;
            boolean r0 = X.C568800MCl.LJ()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = r7.f3832Y
            r5 = 8
            if (r0 != 0) goto L11
            r7.A2(r5)
            return
        L11:
            X.0yMu r0 = r7.y
            int r0 = r0.LJJ()
            r4 = 1
            r3 = 0
            if (r0 != 0) goto L7f
            com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel r6 = r7.L
            X.0yMu r0 = r7.y
            java.lang.String r2 = r0.LJIIZILJ()
            X.0yMu r0 = r7.y
            com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession r0 = (com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession) r0
            long r0 = r0.LJJZZIII()
            java.lang.Long r0 = r6.cl1(r0, r2)
            if (r0 != 0) goto L37
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L37:
            long r0 = r0.longValue()
            kotlin.Pair r2 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager.LJJIFFI(r0)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L73
            android.widget.ImageView r1 = r7.G
            int r0 = r7.Q
            r7.J2(r1, r0)
            r7.A2(r3)
            android.widget.ImageView r0 = r7.c
            r0.setVisibility(r5)
        L5a:
            r7.N = r2
            r7.D2()
            java.lang.Object r0 = r2.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L77
            X.0yMu r0 = r7.y
            com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession r0 = (com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession) r0
            r0.LJJLIIIJLJLI(r4)
            return
        L73:
            r7.A2(r5)
            goto L5a
        L77:
            X.0yMu r0 = r7.y
            com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession r0 = (com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession) r0
            r0.LJJLIIIJLJLI(r3)
            return
        L7f:
            X.0yMu r0 = r7.y
            int r1 = r0.LJJ()
            r0 = 20
            if (r1 != r0) goto Le7
            com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel r1 = r7.L
            X.0yMu r0 = r7.y
            java.lang.String r0 = r0.LJIIZILJ()
            com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo r1 = r1.al1(r0)
            if (r1 == 0) goto Lda
            boolean r0 = r1.getOnline()
            java.lang.String r2 = r1.getToastContent()
            if (r0 == 0) goto Ldb
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Ldb
            android.widget.ImageView r1 = r7.G
            int r0 = r7.Q
            r7.J2(r1, r0)
            r7.A2(r3)
        Lb1:
            kotlin.Pair r1 = new kotlin.Pair
            android.widget.ImageView r0 = r7.G
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Ld8
            r0 = 1
        Lbc:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.<init>(r0, r2)
            r7.N = r1
            r7.D2()
            android.widget.ImageView r0 = r7.G
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Ldf
            X.0yMu r0 = r7.y
            com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession r0 = (com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession) r0
            r0.LJJLIIIJLJLI(r4)
            return
        Ld8:
            r0 = 0
            goto Lbc
        Lda:
            r2 = 0
        Ldb:
            r7.A2(r5)
            goto Lb1
        Ldf:
            X.0yMu r0 = r7.y
            com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession r0 = (com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession) r0
            r0.LJJLIIIJLJLI(r3)
            return
        Le7:
            r7.A2(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859030yMs.C2():void");
    }

    public final void D2() {
        String strValueOf;
        boolean z;
        if (this.f3830O && this.y != null && this.N != null && this.L.Zk1() != null && this.L.Zk1().getValue() != null && this.L.Zk1().getValue().intValue() > 0) {
            if ((this.y.LJJ() == 0 && !TextUtils.isEmpty(this.N.getSecond())) || this.y.LJJ() == 20) {
                Pair<Boolean, String> pair = this.L.bl1().get(this.y.LJIIZILJ());
                if (pair == null || this.N.getFirst() != pair.getFirst()) {
                    if (this.y.LJJ() == 20) {
                        strValueOf = this.y.LJIIZILJ();
                    } else {
                        strValueOf = String.valueOf(((ChatSession) this.y).LJJZZIII());
                    }
                    if (this.y.LJJ() == 20) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1848800y6N.LLFF("online_status_cell_show", this.N.getSecond(), strValueOf, z, this.N.getFirst().booleanValue());
                }
                this.L.bl1().put(this.y.LJIIZILJ(), this.N);
            }
        }
    }

    public final void I2() {
        boolean z;
        String strRelease;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Conversation conversationG2 = G2();
        if (conversationG2 != null) {
            if (conversationG2.getSettingInfo() != null && conversationG2.getSettingInfo().isMute()) {
                spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b9e)).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (conversationG2.isStickTop()) {
                spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ba2)).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        AbstractC1859050yMu abstractC1859050yMu = this.y;
        if (abstractC1859050yMu != null) {
            String strLIZLLL = C1860740yPd.LIZLLL(abstractC1859050yMu);
            if (!TextUtils.isEmpty(strLIZLLL)) {
                spannableStringBuilder.append((CharSequence) strLIZLLL).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            C1858990yMo c1858990yMo = this.r;
            int iLJJII = this.y.LJJII();
            c1858990yMo.getClass();
            if (iLJJII > 0) {
                SessionRedDotViewStub sessionRedDotViewStub = c1858990yMo.LIZIZ;
                if (sessionRedDotViewStub != null && sessionRedDotViewStub.LIZLLL() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1858990yMo.LIZJ.getString(R.string.__res_0x7f114272, String.valueOf(iLJJII)));
                    sb.append(',');
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    SessionRedDotViewStub sessionRedDotViewStub2 = c1858990yMo.LIZIZ;
                    if (sessionRedDotViewStub2 != null && sessionRedDotViewStub2.LJ() == 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(c1858990yMo.LIZJ.getString(R.string.__res_0x7f113aa1));
                        sb2.append(',');
                        strRelease = StringBuilderCache.release(sb2);
                    }
                }
                if (strRelease != null) {
                    spannableStringBuilder.append((CharSequence) strRelease);
                }
            }
        }
        AppCompatTextView appCompatTextView = this.n;
        if (appCompatTextView != null && appCompatTextView.getText() != null) {
            spannableStringBuilder.append(this.n.getText());
        }
        DmtTextView dmtTextView = this.I;
        if (dmtTextView != null && dmtTextView.getText() != null) {
            spannableStringBuilder.append((CharSequence) String.valueOf(this.I.getText())).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        AbstractC1859050yMu abstractC1859050yMu2 = this.y;
        if ((abstractC1859050yMu2 instanceof ChatSession) && ((IMBaseSession) abstractC1859050yMu2).LJJLIIIJILLIZJL()) {
            spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa4)).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
        } else {
            AbstractC1859050yMu abstractC1859050yMu3 = this.y;
            if ((abstractC1859050yMu3 instanceof GroupSession) && ((IMBaseSession) abstractC1859050yMu3).LJJLIIIJILLIZJL()) {
                spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa5)).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        C1435805cv.LIZJ(this.itemView, spannableStringBuilder.toString());
    }

    @Override // X.C1859020yMr
    public final void s2(C1858880yMd c1858880yMd) {
        super.s2(c1858880yMd);
        this.f3830O = true;
        D2();
    }

    public final void A2(int i) {
        AbstractC1859050yMu abstractC1859050yMu = this.y;
        if (abstractC1859050yMu != null) {
            abstractC1859050yMu.LJJIJL().getClass();
        }
        this.G.setVisibility(i);
    }

    public final void H2(int i) {
        AvatarImageView avatarImageView = this.b;
        if (avatarImageView != null) {
            ViewGroup.LayoutParams layoutParams = avatarImageView.getLayoutParams();
            layoutParams.height = i;
            layoutParams.width = i;
            ViewGroup.LayoutParams layoutParams2 = this.V.getLayoutParams();
            layoutParams2.height = i;
            layoutParams2.width = i;
            int paddingEnd = this.a.getPaddingEnd();
            int paddingTop = this.a.getPaddingTop();
            int paddingBottom = this.a.getPaddingBottom();
            this.d.getLayoutParams();
            this.a.setPadding(UnitUtils.dp2px(16.0d), paddingTop, paddingEnd, paddingBottom);
        }
    }

    @Override // X.C1859020yMr
    public final void onSessionUpdate(C1859100yMz c1859100yMz) {
        AbstractC1859050yMu abstractC1859050yMu = this.y;
        if (abstractC1859050yMu != null && TextUtils.equals(abstractC1859050yMu.LJIIZILJ(), c1859100yMz.LIZ)) {
            if (c1859100yMz.LIZJ == 1) {
                try {
                    this.r.LIZJ(this.y);
                    t2();
                    I2();
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.str3.ses.ses10", "osesu", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                    return;
                }
            }
            super.onSessionUpdate(c1859100yMz);
        }
    }

    @Override // X.C1859020yMr
    public void h2(LifecycleOwner lifecycleOwner) {
        super.h2(lifecycleOwner);
        if (this.itemView.getContext() instanceof FragmentActivity) {
            this.L.Zk1().observe((ComponentActivity) this.itemView.getContext(), this.M);
            ((LiveData) this.T.c.getValue()).observe((ComponentActivity) this.itemView.getContext(), this.U);
            this.R.h.observe((ComponentActivity) this.itemView.getContext(), this.S);
        }
    }

    @Override // X.C1859020yMr
    public void j2(AbstractC1859050yMu abstractC1859050yMu, int i) {
        i2(i, abstractC1859050yMu);
    }

    public final void J2(ImageView imageView, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
        if (this.W) {
            int iDp2px = UnitUtils.dp2px(2.0d);
            C2030107qa.LIZ(imageView, Float.valueOf(16.0f), Float.valueOf(16.0f));
            int i2 = -iDp2px;
            marginLayoutParams.setMargins(0, 0, i2, i2);
            imageView.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
            imageView.requestLayout();
            return;
        }
        C2030107qa.LIZ(imageView, Float.valueOf(22.0f), Float.valueOf(22.0f));
        int i3 = this.P;
        marginLayoutParams.setMargins(0, 0, i3, i3);
        imageView.setPadding(i, i, i, i);
        imageView.requestLayout();
    }

    @Override // X.C1859020yMr
    public final void i2(int i, AbstractC1859050yMu abstractC1859050yMu) {
        boolean z;
        boolean z2;
        super.i2(i, abstractC1859050yMu);
        this.N = null;
        final Conversation conversationG2 = G2();
        if (conversationG2 != null && SettingsManager.getInstance().getIntValue("im_debug_setting", 0) <= 5) {
            if (this.y.LJJ() == 20) {
                z = true;
            } else {
                z = false;
            }
            boolean zLJLJI = GroupConfigsManager.LJLJI(conversationG2);
            boolean zLJJLJLI = GroupConfigsManager.LJJLJLI(conversationG2);
            boolean zLJJLIIIJ = GroupConfigsManager.LJJLIIIJ(conversationG2);
            boolean zLJLIIIL = GroupConfigsManager.LJLIIIL(conversationG2);
            boolean zLLIIZ = GroupConfigsManager.LLIIZ(conversationG2);
            boolean zLJJZ = GroupConfigsManager.LJJZ(conversationG2);
            boolean zLJIILIIL = GroupConfigsManager.LJIILIIL(conversationG2);
            boolean zLJZL = GroupConfigsManager.LJZL(conversationG2);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getHostEnv().LJIIL();
            if (z) {
                SessionHintGenerator sessionHintGenerator = this.C;
                final Context context = this.itemView.getContext();
                final AbstractC1859050yMu abstractC1859050yMu2 = this.y;
                sessionHintGenerator.LIZJ(new AbstractC1859420yNV(context, conversationG2, abstractC1859050yMu2) { // from class: X.0up1
                    public final Context LJ;
                    public final Conversation LJFF;

                    @Override // X.AbstractC1859420yNV
                    public final int LJ() {
                        return 34;
                    }

                    @Override // X.AbstractC1859420yNV
                    public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                        String nickName;
                        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                        String string = null;
                        if (ConversationExtKt.LLILZIL(this.LJFF)) {
                            RecommendGroupInviteCardContent recommendGroupInviteCardContent = (RecommendGroupInviteCardContent) C0K4F.LIZIZ(RecommendGroupInviteCardContent.class, this.LJFF.getLocalExt().get("a:s_recommend_group_inivite_card"));
                            if (recommendGroupInviteCardContent != null) {
                                StringBuilder sb = new StringBuilder(this.LJ.getString(R.string.__res_0x7f11474c));
                                List<RecommendGroupInviteCardContent.MentionUser> recommendUsers = recommendGroupInviteCardContent.getRecommendUsers();
                                if (recommendUsers != null) {
                                    for (RecommendGroupInviteCardContent.MentionUser mentionUser : recommendUsers) {
                                        C0FF8 c0ff8 = new C0FF8();
                                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                                        c0ff8.LIZ.LJ = "RecommendGroupInviteSessionHint-getHintText";
                                        String userId = mentionUser.getUserId();
                                        UserRequestParam userRequestParam = c0ff8.LIZ;
                                        userRequestParam.LIZ = userId;
                                        IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                                        if (iMUserLJJ != null) {
                                            nickName = C1729700v0H.LJIILL(iMUserLJJ, true, "contact.name", this.LJFF.getConversationId());
                                        } else {
                                            nickName = mentionUser.getNickName();
                                        }
                                        if (nickName != null) {
                                            sb.append("@");
                                            sb.append(nickName);
                                            sb.append(" ");
                                        }
                                    }
                                }
                                string = StringsKt__StringsKt.removeSuffix(sb, " ").toString();
                            }
                            hintGetCallBack.invoke(string);
                            return;
                        }
                        if (ConversationExtKt.LLIZLLLIL(this.LJFF) && this.LJFF.getLocalExt().containsKey("a:s_recommend_group_inivite_card")) {
                            this.LJFF.getLocalExt().remove("a:s_recommend_group_inivite_card");
                            String conversationId = this.LJFF.getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
                            Map<String, String> localExt = this.LJFF.getLocalExt();
                            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                            conversationModelImplLIZ.LJJ(localExt, null);
                        }
                        hintGetCallBack.invoke(null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(abstractC1859050yMu2, "session");
                        Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                        this.LJ = context;
                        this.LJFF = conversationG2;
                    }
                });
                if (zLJZL) {
                    SessionHintGenerator sessionHintGenerator2 = this.C;
                    final Context context2 = this.itemView.getContext();
                    final AbstractC1859050yMu abstractC1859050yMu3 = this.y;
                    sessionHintGenerator2.LIZJ(new AbstractC1859420yNV(context2, conversationG2, abstractC1859050yMu3) { // from class: X.0vSS
                        public final Conversation LJ;
                        public final AbstractC1859050yMu LJFF;

                        @Override // X.AbstractC1859420yNV
                        public final int LJ() {
                            return 25;
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            String str;
                            String strLIZ;
                            String str2;
                            Map<String, String> localExt;
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            Conversation conversation = this.LJ;
                            if (conversation == null || (localExt = conversation.getLocalExt()) == null || (str = localExt.get("a:s_expired_vip_tip_msg")) == null) {
                                str = "";
                            }
                            if (str.length() == 0) {
                                hintGetCallBack.invoke("");
                                return;
                            }
                            int iLIZIZ = C522410KUa.LIZIZ(-1, str);
                            if (iLIZIZ == 0) {
                                strLIZ = ImGroupAutoRemoveExpiredVipTextSetting.LIZ().LIZIZ();
                                if (strLIZ == null) {
                                    strLIZ = "";
                                }
                                if (strLIZ.length() == 0) {
                                    strLIZ = this.LIZ.getString(R.string.__res_0x7f113b7d);
                                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
                                }
                            } else if (iLIZIZ <= 0) {
                                strLIZ = "";
                            } else {
                                strLIZ = ImGroupAutoRemoveExpiredVipTextSetting.LIZ().LIZ();
                                if (strLIZ == null) {
                                    strLIZ = "";
                                }
                                if (strLIZ.length() == 0) {
                                    strLIZ = this.LIZ.getString(R.string.__res_0x7f113b7c, Integer.valueOf(iLIZIZ));
                                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
                                }
                            }
                            if (strLIZ.length() == 0) {
                                hintGetCallBack.invoke("");
                                return;
                            }
                            AbstractC1859050yMu abstractC1859050yMu4 = this.LJFF;
                            if (abstractC1859050yMu4 instanceof C1747190vSU) {
                                C1747190vSU c1747190vSU = (C1747190vSU) abstractC1859050yMu4;
                                c1747190vSU.M = true;
                                if (iLIZIZ > 0) {
                                    str2 = "7d_before";
                                } else {
                                    str2 = "expired_day";
                                }
                                c1747190vSU.getClass();
                                c1747190vSU.N = str2;
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) strLIZ);
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), 0, strLIZ.length(), 33);
                            hintGetCallBack.invoke(spannableStringBuilder);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context2);
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(abstractC1859050yMu3, "session");
                            this.LJ = conversationG2;
                            this.LJFF = abstractC1859050yMu3;
                        }
                    });
                }
                if (zLJLJI) {
                    SessionHintGenerator sessionHintGenerator3 = this.C;
                    final Context context3 = this.itemView.getContext();
                    final AbstractC1859050yMu abstractC1859050yMu4 = this.y;
                    sessionHintGenerator3.LIZJ(new AbstractC1716460uev(context3, conversationG2, abstractC1859050yMu4) { // from class: X.0uew
                        @Override // X.AbstractC1859420yNV
                        public final int LJ() {
                            return 19;
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIIJ() {
                            return "5";
                        }

                        @Override // X.AbstractC1716460uev
                        public final int LJIILJJIL() {
                            return 1;
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIIJJI() {
                            String string = this.LIZ.getString(R.string.__res_0x7f113f65);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIILIIL() {
                            String string = this.LIZ.getString(R.string.__res_0x7f11448d);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }

                        @Override // X.AbstractC1716460uev
                        public final void LJIJI() {
                            AbstractC1859050yMu abstractC1859050yMu5 = this.LJ;
                            if (abstractC1859050yMu5 instanceof C1747190vSU) {
                                ((C1747190vSU) abstractC1859050yMu5).f3727J = true;
                            }
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIIL(int i2) {
                            String string = this.LIZ.getString(R.string.__res_0x7f113f66, Integer.valueOf(i2));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }

                        @Override // X.AbstractC1716460uev
                        public final void LJIILLIIL(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            LJIIZILJ(i2, "a:s_milestone_birthday_wish_msg", hintGetCallBack);
                        }

                        @Override // X.AbstractC1716460uev
                        public final void LJIILL(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            CharSequence charSequenceLJIJ = LJIJ();
                            if (!TextUtils.isEmpty(charSequenceLJIJ)) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('[');
                                sb.append(this.LIZ.getString(R.string.__res_0x7f11448e));
                                sb.append(']');
                                String strRelease = StringBuilderCache.release(sb);
                                spannableStringBuilder.append((CharSequence) strRelease);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), 0, strRelease.length(), 33);
                                spannableStringBuilder.append(charSequenceLJIJ);
                                LJIJI();
                                hintGetCallBack.invoke(spannableStringBuilder);
                                return;
                            }
                            hintGetCallBack.invoke("");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context3, conversationG2, abstractC1859050yMu4);
                            Intrinsics.checkNotNullParameter(context3, "context");
                            Intrinsics.checkNotNullParameter(abstractC1859050yMu4, "session");
                            Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                        }
                    });
                    SessionHintGenerator sessionHintGenerator4 = this.C;
                    final Context context4 = this.itemView.getContext();
                    final AbstractC1859050yMu abstractC1859050yMu5 = this.y;
                    sessionHintGenerator4.LIZJ(new AbstractC1716460uev(context4, conversationG2, abstractC1859050yMu5) { // from class: X.0uez
                        @Override // X.AbstractC1859420yNV
                        public final int LJ() {
                            return 23;
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIIJ() {
                            return "7";
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIIJJI() {
                            return "";
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIIL(int i2) {
                            return "";
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIILIIL() {
                            return "";
                        }

                        @Override // X.AbstractC1716460uev
                        public final int LJIILJJIL() {
                            return 3;
                        }

                        @Override // X.AbstractC1716460uev
                        public final void LJIJI() {
                            AbstractC1859050yMu abstractC1859050yMu6 = this.LJ;
                            if (abstractC1859050yMu6 instanceof C1747190vSU) {
                                ((C1747190vSU) abstractC1859050yMu6).L = true;
                            }
                        }

                        @Override // X.AbstractC1716460uev
                        public final void LJIILLIIL(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            LJIIZILJ(i2, "a:milestone_live_anniversary_wish", hintGetCallBack);
                        }

                        @Override // X.AbstractC1716460uev
                        public final void LJIILL(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            CharSequence charSequenceLJIJ = LJIJ();
                            if (!TextUtils.isEmpty(charSequenceLJIJ)) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('[');
                                sb.append(this.LIZ.getString(R.string.__res_0x7f114492));
                                sb.append(']');
                                String strRelease = StringBuilderCache.release(sb);
                                spannableStringBuilder.append((CharSequence) strRelease);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), 0, strRelease.length(), 33);
                                spannableStringBuilder.append(charSequenceLJIJ);
                                LJIJI();
                                hintGetCallBack.invoke(spannableStringBuilder);
                                return;
                            }
                            hintGetCallBack.invoke("");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context4, conversationG2, abstractC1859050yMu5);
                            Intrinsics.checkNotNullParameter(context4, "context");
                            Intrinsics.checkNotNullParameter(abstractC1859050yMu5, "session");
                            Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                        }

                        /* JADX WARN: Removed duplicated region for block: B:12:0x0039 A[PHI: r2
                          0x0039: PHI (r2v6 java.lang.String) = (r2v4 java.lang.String), (r2v7 java.lang.String) binds: [B:11:0x0037, B:9:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[PHI: r2
                          0x006d: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:25:0x006b, B:23:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // X.AbstractC1716460uev
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.CharSequence LJIIIIZZ(int r8, com.bytedance.im.core.model.Message r9, java.lang.String r10, int r11) {
                            /*
                                r7 = this;
                                java.lang.String r0 = "message"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                                java.lang.String r0 = "key"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                                r0 = -1
                                java.lang.String r4 = ""
                                if (r8 == r0) goto L8c
                                if (r8 <= 0) goto L8c
                                java.util.Map r1 = r9.getExt()
                                java.lang.String r0 = "a:hint"
                                java.lang.Object r1 = r1.get(r0)
                                java.lang.String r1 = (java.lang.String) r1
                                java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.MileStoneHintInfo> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.MileStoneHintInfo.class
                                java.lang.Object r1 = X.C0K4F.LIZIZ(r0, r1)
                                com.ss.android.ugc.aweme.im.sdk.chat.model.MileStoneHintInfo r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.MileStoneHintInfo) r1
                                boolean r0 = r9.isRecalled()
                                r6 = 0
                                r5 = 33
                                if (r0 != 0) goto L58
                                if (r1 == 0) goto L36
                                java.lang.String r2 = r1.getHintTheme()
                                if (r2 != 0) goto L39
                            L36:
                                r2 = r4
                                if (r1 == 0) goto L40
                            L39:
                                java.lang.String r0 = r1.getHintDesc()
                                if (r0 == 0) goto L40
                                r4 = r0
                            L40:
                                android.text.SpannableStringBuilder r3 = new android.text.SpannableStringBuilder
                                r3.<init>()
                                r3.append(r2)
                                android.text.style.ForegroundColorSpan r1 = new android.text.style.ForegroundColorSpan
                                r1.<init>(r11)
                                int r0 = r2.length()
                                r3.setSpan(r1, r6, r0, r5)
                                r3.append(r4)
                                return r3
                            L58:
                                r0 = 1
                                if (r8 != r0) goto L62
                                com.bytedance.im.core.model.Conversation r1 = r7.LJFF
                                r0 = 0
                                com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLFZ(r1, r10, r4, r0)
                                return r4
                            L62:
                                if (r1 == 0) goto L6a
                                java.lang.String r2 = r1.getHintTheme()
                                if (r2 != 0) goto L6d
                            L6a:
                                r2 = r4
                                if (r1 == 0) goto L74
                            L6d:
                                java.lang.String r0 = r1.getHintDesc()
                                if (r0 == 0) goto L74
                                r4 = r0
                            L74:
                                android.text.SpannableStringBuilder r3 = new android.text.SpannableStringBuilder
                                r3.<init>()
                                r3.append(r2)
                                android.text.style.ForegroundColorSpan r1 = new android.text.style.ForegroundColorSpan
                                r1.<init>(r11)
                                int r0 = r2.length()
                                r3.setSpan(r1, r6, r0, r5)
                                r3.append(r4)
                                return r3
                            L8c:
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1716500uez.LJIIIIZZ(int, com.bytedance.im.core.model.Message, java.lang.String, int):java.lang.CharSequence");
                        }
                    });
                    SessionHintGenerator sessionHintGenerator5 = this.C;
                    final Context context5 = this.itemView.getContext();
                    final AbstractC1859050yMu abstractC1859050yMu6 = this.y;
                    sessionHintGenerator5.LIZJ(new AbstractC1716460uev(context5, conversationG2, abstractC1859050yMu6) { // from class: X.0uex
                        @Override // X.AbstractC1859420yNV
                        public final int LJ() {
                            return 20;
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIIJ() {
                            return "6";
                        }

                        @Override // X.AbstractC1716460uev
                        public final int LJIILJJIL() {
                            return 2;
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIIJJI() {
                            String string = this.LIZ.getString(R.string.__res_0x7f113f67);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIILIIL() {
                            String string = this.LIZ.getString(R.string.__res_0x7f11448f);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }

                        @Override // X.AbstractC1716460uev
                        public final void LJIJI() {
                            AbstractC1859050yMu abstractC1859050yMu7 = this.LJ;
                            if (abstractC1859050yMu7 instanceof C1747190vSU) {
                                ((C1747190vSU) abstractC1859050yMu7).I = true;
                            }
                        }

                        @Override // X.AbstractC1716460uev
                        public final String LJIIL(int i2) {
                            String string = this.LIZ.getString(R.string.__res_0x7f113f68, Integer.valueOf(i2));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }

                        @Override // X.AbstractC1716460uev
                        public final void LJIILLIIL(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            LJIIZILJ(i2, "a:s_milestone_fans_count_wish_msg", hintGetCallBack);
                        }

                        @Override // X.AbstractC1716460uev
                        public final void LJIILL(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            CharSequence charSequenceLJIJ = LJIJ();
                            if (!TextUtils.isEmpty(charSequenceLJIJ)) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                spannableStringBuilder.append(charSequenceLJIJ);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), 0, ((String) charSequenceLJIJ).length(), 33);
                                LJIJI();
                                hintGetCallBack.invoke(spannableStringBuilder);
                                return;
                            }
                            hintGetCallBack.invoke("");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context5, conversationG2, abstractC1859050yMu6);
                            Intrinsics.checkNotNullParameter(context5, "context");
                            Intrinsics.checkNotNullParameter(abstractC1859050yMu6, "session");
                            Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                        }
                    });
                    this.C.LIZJ(new C1716490uey(this.itemView.getContext(), conversationG2, this.y));
                    SessionHintGenerator sessionHintGenerator6 = this.C;
                    final Context context6 = this.itemView.getContext();
                    final AbstractC1859050yMu abstractC1859050yMu7 = this.y;
                    sessionHintGenerator6.LIZJ(new C1716490uey(context6, conversationG2, abstractC1859050yMu7) { // from class: X.0uf0
                        @Override // X.C1716490uey, X.AbstractC1859420yNV
                        public final int LJ() {
                            return 32;
                        }

                        @Override // X.C1716490uey, X.AbstractC1716460uev
                        public final String LJIIJ() {
                            return GeckoXAdapter.DEFAULT_BUCKET_ID;
                        }

                        @Override // X.C1716490uey, X.AbstractC1716460uev
                        public final int LJIILJJIL() {
                            return 5;
                        }

                        @Override // X.C1716490uey, X.AbstractC1716460uev
                        public final void LJIILLIIL(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            LJIIZILJ(i2, "a:s_milestone_group_owner_identity_manage", hintGetCallBack);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context6, conversationG2, abstractC1859050yMu7);
                            Intrinsics.checkNotNullParameter(context6, "context");
                            Intrinsics.checkNotNullParameter(abstractC1859050yMu7, "session");
                            Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                        }
                    });
                }
                if (zLJJLJLI) {
                    platformAbility.getHostEnv().LJIIZILJ().getClass();
                    if (C1858640yMF.LIZJ) {
                        SessionHintGenerator sessionHintGenerator7 = this.C;
                        final Context context7 = this.itemView.getContext();
                        final AbstractC1859050yMu abstractC1859050yMu8 = this.y;
                        sessionHintGenerator7.LIZJ(new AbstractC1859420yNV(context7, conversationG2, abstractC1859050yMu8) { // from class: X.0ufK
                            public final Context LJ;
                            public final AbstractC1859050yMu LJFF;

                            @Override // X.AbstractC1859420yNV
                            public final int LJ() {
                                return 0;
                            }

                            @Override // X.AbstractC1859420yNV
                            public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                                Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                                AbstractC1859050yMu abstractC1859050yMu9 = this.LJFF;
                                if ((abstractC1859050yMu9 instanceof GroupSession) && ((GroupSession) abstractC1859050yMu9).LJJLJLI()) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) this.LJ.getResources().getString(R.string.__res_0x7f1141b7, Integer.valueOf(ImGroupOwnerActiveGuideDaySetting.LIZ()))).setSpan(new ForegroundColorSpan(i2), 0, spannableStringBuilder.length(), 33);
                                    hintGetCallBack.invoke(spannableStringBuilder);
                                    return;
                                }
                                hintGetCallBack.invoke("");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context7);
                                Intrinsics.checkNotNullParameter(context7, "context");
                                Intrinsics.checkNotNullParameter(abstractC1859050yMu8, "session");
                                Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                                this.LJ = context7;
                                this.LJFF = abstractC1859050yMu8;
                            }
                        });
                    }
                }
            }
            SessionHintGenerator sessionHintGenerator8 = this.C;
            final Context context8 = this.itemView.getContext();
            final AbstractC1859050yMu abstractC1859050yMu9 = this.y;
            final SmartImageView smartImageView = this.o;
            final AppCompatTextView appCompatTextView = this.n;
            sessionHintGenerator8.LIZJ(new C1859360yNP(context8, abstractC1859050yMu9, conversationG2, smartImageView, appCompatTextView) { // from class: X.0yNR
                @Override // X.C1859360yNP, X.AbstractC1859420yNV
                public final int LJ() {
                    return 1;
                }

                @Override // X.C1859360yNP, X.AbstractC1859420yNV
                public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                    Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                    if (this.LJFF.LJJ() == 0 || this.LJFF.LJJ() == 20) {
                        AbstractC1859050yMu abstractC1859050yMu10 = this.LJFF;
                        Intrinsics.checkNotNull(abstractC1859050yMu10, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession");
                        if (IMBaseSession.Status.FAILED == ((IMBaseSession) abstractC1859050yMu10).LJJLIIIJ()) {
                            hintGetCallBack.invoke(LJIIIIZZ());
                            return;
                        }
                    }
                    hintGetCallBack.invoke("");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context8, abstractC1859050yMu9, conversationG2, smartImageView, appCompatTextView);
                    Intrinsics.checkNotNullParameter(context8, "context");
                    Intrinsics.checkNotNullParameter(abstractC1859050yMu9, "session");
                    Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                    Intrinsics.checkNotNullParameter(smartImageView, "sessionIcon");
                    Intrinsics.checkNotNullParameter(appCompatTextView, "sessionTextView");
                }
            });
            if (z) {
                if (zLJJLIIIJ) {
                    SessionHintGenerator sessionHintGenerator9 = this.C;
                    final Context context9 = this.itemView.getContext();
                    final AbstractC1859050yMu abstractC1859050yMu10 = this.y;
                    sessionHintGenerator9.LIZJ(new AbstractC1859420yNV(context9, conversationG2, abstractC1859050yMu10) { // from class: X.0vUz
                        public final Context LJ;
                        public final AbstractC1859050yMu LJFF;
                        public final Conversation LJI;

                        @Override // X.AbstractC1859420yNV
                        public final int LJ() {
                            return 2;
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LIZLLL() {
                            AbstractC1859050yMu abstractC1859050yMu11 = this.LJFF;
                            if (abstractC1859050yMu11 instanceof C1747190vSU) {
                                ((C1747190vSU) abstractC1859050yMu11).D = true;
                            }
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LJFF() {
                            C1747190vSU c1747190vSU;
                            super.LJFF();
                            AbstractC1859050yMu abstractC1859050yMu11 = this.LJFF;
                            if ((abstractC1859050yMu11 instanceof C1747190vSU) && (c1747190vSU = (C1747190vSU) abstractC1859050yMu11) != null) {
                                c1747190vSU.D = false;
                            }
                        }

                        @Override // X.AbstractC1859420yNV
                        public final Set<C1753490vce> LIZ() {
                            return SetsKt__SetsKt.mutableSetOf(new C1753490vce(14, false), new C1753490vce(13, false), new C1753490vce(10, false));
                        }

                        public final void LJIIIIZZ(int i2, Function1<? super CharSequence, Unit> function1) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) this.LJ.getResources().getString(R.string.__res_0x7f1137f4)).setSpan(new ForegroundColorSpan(i2), 0, spannableStringBuilder.length(), 33);
                            function1.invoke(spannableStringBuilder);
                            C1731340v2v.LIZ(this.LJI, "a:s_un_read_coupon_msg", ProfileManager.VERSION);
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            String str;
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            if (ConversationExtKt.LJLJL(this.LJI)) {
                                Map<String, String> localExt = this.LJI.getLocalExt();
                                if (localExt != null) {
                                    str = localExt.get("a:s_un_read_coupon_msg");
                                } else {
                                    str = null;
                                }
                                if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual(str, "0")) {
                                    LJIIIIZZ(i2, hintGetCallBack);
                                    return;
                                } else {
                                    hintGetCallBack.invoke("");
                                    return;
                                }
                            }
                            List<Message> unreadGroupOwnerMessages = this.LJI.getUnreadGroupOwnerMessages();
                            if (unreadGroupOwnerMessages != null && !unreadGroupOwnerMessages.isEmpty()) {
                                if (!(unreadGroupOwnerMessages instanceof Collection) || !unreadGroupOwnerMessages.isEmpty()) {
                                    Iterator<T> it = unreadGroupOwnerMessages.iterator();
                                    while (it.hasNext()) {
                                        if (CommonExtKt.LJJ((Message) it.next())) {
                                            LJIIIIZZ(i2, hintGetCallBack);
                                            return;
                                        }
                                    }
                                }
                                hintGetCallBack.invoke("");
                                return;
                            }
                            hintGetCallBack.invoke("");
                            C1731340v2v.LIZ(this.LJI, "a:s_un_read_group_owner_msg", "0");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context9);
                            Intrinsics.checkNotNullParameter(context9, "context");
                            Intrinsics.checkNotNullParameter(abstractC1859050yMu10, "session");
                            Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                            this.LJ = context9;
                            this.LJFF = abstractC1859050yMu10;
                            this.LJI = conversationG2;
                        }
                    });
                }
                if (zLJLIIIL) {
                    SessionHintGenerator sessionHintGenerator10 = this.C;
                    final Context context10 = this.itemView.getContext();
                    final AbstractC1859050yMu abstractC1859050yMu11 = this.y;
                    sessionHintGenerator10.LIZJ(new AbstractC1859420yNV(context10, conversationG2, abstractC1859050yMu11) { // from class: X.0v2t
                        public final Conversation LJ;

                        @Override // X.AbstractC1859420yNV
                        public final int LJ() {
                            return 17;
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            LiveAdvancedNoticeContent liveAdvancedNoticeContent;
                            String msgHint;
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            String str = "";
                            if (ConversationExtKt.LJLJL(this.LJ)) {
                                String str2 = this.LJ.getLocalExt().get("a:s_un_read_live_advance_msg");
                                if (!TextUtils.isEmpty(str2) && !Intrinsics.areEqual(str2, "0")) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append('[');
                                    sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1143bd));
                                    sb.append(']');
                                    spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                                    int length = spannableStringBuilder.length();
                                    spannableStringBuilder.append((CharSequence) str2);
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), 0, length, 33);
                                    hintGetCallBack.invoke(spannableStringBuilder);
                                    return;
                                }
                                hintGetCallBack.invoke("");
                                return;
                            }
                            List<Message> unreadGroupOwnerMessages = this.LJ.getUnreadGroupOwnerMessages();
                            if (unreadGroupOwnerMessages != null && !unreadGroupOwnerMessages.isEmpty()) {
                                List<Message> unreadGroupOwnerMessages2 = this.LJ.getUnreadGroupOwnerMessages();
                                if (unreadGroupOwnerMessages2 != null) {
                                    if (!(unreadGroupOwnerMessages2 instanceof Collection) || !unreadGroupOwnerMessages2.isEmpty()) {
                                        Iterator<T> it = unreadGroupOwnerMessages2.iterator();
                                        while (it.hasNext()) {
                                            if (CommonExtKt.LJJIIZ((Message) it.next())) {
                                            }
                                        }
                                    }
                                    hintGetCallBack.invoke("");
                                    return;
                                }
                                List<Message> unreadGroupOwnerMessages3 = this.LJ.getUnreadGroupOwnerMessages();
                                Intrinsics.checkNotNullExpressionValue(unreadGroupOwnerMessages3, "getUnreadGroupOwnerMessages(...)");
                                for (Message message : unreadGroupOwnerMessages3) {
                                    if (CommonExtKt.LJJIIZ(message)) {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        if (message.getMsgType() == 84) {
                                            try {
                                                liveAdvancedNoticeContent = (LiveAdvancedNoticeContent) GsonUtil.LJ(LiveAdvancedNoticeContent.class, message.getContent());
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ses.hin.liv479", "slivadvhinrea1", "java/lang/Exception", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                liveAdvancedNoticeContent = null;
                                            }
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append('[');
                                            sb2.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1143bd));
                                            sb2.append(']');
                                            spannableStringBuilder2.append((CharSequence) StringBuilderCache.release(sb2));
                                            int length2 = spannableStringBuilder2.length();
                                            if (liveAdvancedNoticeContent != null) {
                                                spannableStringBuilder2.append((CharSequence) liveAdvancedNoticeContent.getMsgHint());
                                            }
                                            Conversation conversation = this.LJ;
                                            if (liveAdvancedNoticeContent != null && (msgHint = liveAdvancedNoticeContent.getMsgHint()) != null) {
                                                str = msgHint;
                                            }
                                            C1731340v2v.LIZ(conversation, "a:s_un_read_live_advance_msg", str);
                                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(i2), 0, length2, 33);
                                        }
                                        hintGetCallBack.invoke(spannableStringBuilder2);
                                        return;
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            hintGetCallBack.invoke("");
                            C1731340v2v.LIZ(this.LJ, "a:s_un_read_group_owner_msg", "0");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context10);
                            Intrinsics.checkNotNullParameter(context10, "context");
                            Intrinsics.checkNotNullParameter(abstractC1859050yMu11, "session");
                            Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                            this.LJ = conversationG2;
                        }
                    });
                }
            }
            platformAbility.getHostEnv().LJIIZILJ().getClass();
            if (C1858640yMF.LJIIIIZZ) {
                SessionHintGenerator sessionHintGenerator11 = this.C;
                final Context context11 = this.itemView.getContext();
                sessionHintGenerator11.LIZJ(new AbstractC1859420yNV(context11, conversationG2) { // from class: X.0vV3
                    public final Conversation LJ;

                    @Override // X.AbstractC1859420yNV
                    public final int LJ() {
                        return 33;
                    }

                    @Override // X.AbstractC1859420yNV
                    public final Set<C1753490vce> LIZ() {
                        return SetsKt__SetsKt.mutableSetOf(new C1753490vce(10, false));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context11);
                        Intrinsics.checkNotNullParameter(context11, "context");
                        this.LJ = conversationG2;
                    }

                    @Override // X.AbstractC1859420yNV
                    public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                        if (C1731340v2v.LIZJ(this.LJ)) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113ce0));
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), 0, spannableStringBuilder.length(), 33);
                            hintGetCallBack.invoke(spannableStringBuilder);
                            return;
                        }
                        hintGetCallBack.invoke("");
                    }
                });
            }
            if (z) {
                if (zLLIIZ) {
                    SessionHintGenerator sessionHintGenerator12 = this.C;
                    final AbstractC1859050yMu abstractC1859050yMu12 = this.y;
                    final Context context12 = this.itemView.getContext();
                    sessionHintGenerator12.LIZJ(new AbstractC1859420yNV(context12, conversationG2, abstractC1859050yMu12) { // from class: X.0ufH
                        public static final /* synthetic */ int LJII = 0;
                        public final Conversation LJ;
                        public final AbstractC1859050yMu LJFF;
                        public final Context LJI;

                        @Override // X.AbstractC1859420yNV
                        public final int LJ() {
                            return 16;
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            int i3;
                            int i4;
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            AbstractC1859050yMu abstractC1859050yMu13 = this.LJFF;
                            if ((abstractC1859050yMu13 instanceof GroupSession) && ((GroupSession) abstractC1859050yMu13).LJJLL()) {
                                hintGetCallBack.invoke("");
                                return;
                            }
                            C1716290uee c1716290ueeLJLJJI = ConversationExtKt.LJLJJI(this.LJ);
                            String str = c1716290ueeLJLJJI.LIZIZ;
                            if (str.length() == 0) {
                                hintGetCallBack.invoke("");
                                return;
                            }
                            String localKV = this.LJ.getLocalKV("a:s_last_show_hint_urge_id");
                            if (localKV == null) {
                                localKV = "";
                            }
                            if (localKV.length() != 0 && Intrinsics.areEqual(localKV, str)) {
                                hintGetCallBack.invoke("");
                                return;
                            }
                            AbstractC1859050yMu abstractC1859050yMu14 = this.LJFF;
                            if (abstractC1859050yMu14 instanceof C1747190vSU) {
                                C1747190vSU c1747190vSU = (C1747190vSU) abstractC1859050yMu14;
                                c1747190vSU.F = true;
                                c1747190vSU.getClass();
                                c1747190vSU.G = str;
                            }
                            if (Intrinsics.areEqual(C0FQE.LIZIZ().getUid(), String.valueOf(this.LJ.getCoreInfo().getOwner()))) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Context context13 = this.LJI;
                                int i5 = c1716290ueeLJLJJI.LIZ;
                                if (i5 != 1 && i5 == 2) {
                                    i4 = R.string.__res_0x7f114c83;
                                } else {
                                    i4 = R.string.__res_0x7f114c92;
                                }
                                spannableStringBuilder.append(context13.getText(i4));
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), 0, spannableStringBuilder.length(), 33);
                                hintGetCallBack.invoke(spannableStringBuilder);
                                return;
                            }
                            Context context14 = this.LJI;
                            int i6 = c1716290ueeLJLJJI.LIZ;
                            if (i6 != 1 && i6 == 2) {
                                i3 = R.string.__res_0x7f114c82;
                            } else {
                                i3 = R.string.__res_0x7f114c91;
                            }
                            hintGetCallBack.invoke(context14.getText(i3));
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context12);
                            Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                            Intrinsics.checkNotNullParameter(abstractC1859050yMu12, "session");
                            Intrinsics.checkNotNullParameter(context12, "context");
                            this.LJ = conversationG2;
                            this.LJFF = abstractC1859050yMu12;
                            this.LJI = context12;
                        }
                    });
                }
                if (zLJJZ) {
                    SessionHintGenerator sessionHintGenerator13 = this.C;
                    final Context context13 = this.itemView.getContext();
                    final AbstractC1859050yMu abstractC1859050yMu13 = this.y;
                    sessionHintGenerator13.LIZJ(new AbstractC1859420yNV(context13, conversationG2, abstractC1859050yMu13) { // from class: X.0v2w
                        public final Context LJ;
                        public final AbstractC1859050yMu LJFF;
                        public final Conversation LJI;

                        @Override // X.AbstractC1859420yNV
                        public final int LJ() {
                            return 18;
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LIZLLL() {
                            AbstractC1859050yMu abstractC1859050yMu14 = this.LJFF;
                            if (abstractC1859050yMu14 instanceof C1747190vSU) {
                                ((C1747190vSU) abstractC1859050yMu14).E = true;
                            }
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LJFF() {
                            C1747190vSU c1747190vSU;
                            super.LJFF();
                            AbstractC1859050yMu abstractC1859050yMu14 = this.LJFF;
                            if ((abstractC1859050yMu14 instanceof C1747190vSU) && (c1747190vSU = (C1747190vSU) abstractC1859050yMu14) != null) {
                                c1747190vSU.E = false;
                            }
                        }

                        public final void LJIIIIZZ(int i2, Function1<? super CharSequence, Unit> function1) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) this.LJ.getResources().getString(R.string.__res_0x7f1137fe)).setSpan(new ForegroundColorSpan(i2), 0, spannableStringBuilder.length(), 33);
                            function1.invoke(spannableStringBuilder);
                            C1731340v2v.LIZ(this.LJI, "a:s_un_read_vote_msg", ProfileManager.VERSION);
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            if (ConversationExtKt.LJLJL(this.LJI)) {
                                String str = this.LJI.getLocalExt().get("a:s_un_read_vote_msg");
                                if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual(str, "0")) {
                                    LJIIIIZZ(i2, hintGetCallBack);
                                    return;
                                } else {
                                    hintGetCallBack.invoke("");
                                    return;
                                }
                            }
                            List<Message> unreadGroupOwnerMessages = this.LJI.getUnreadGroupOwnerMessages();
                            if (unreadGroupOwnerMessages != null && !unreadGroupOwnerMessages.isEmpty()) {
                                if (!(unreadGroupOwnerMessages instanceof Collection) || !unreadGroupOwnerMessages.isEmpty()) {
                                    Iterator<T> it = unreadGroupOwnerMessages.iterator();
                                    while (it.hasNext()) {
                                        if (CommonExtKt.LJJIIJ((Message) it.next())) {
                                            LJIIIIZZ(i2, hintGetCallBack);
                                            return;
                                        }
                                    }
                                }
                                hintGetCallBack.invoke("");
                                return;
                            }
                            hintGetCallBack.invoke("");
                            C1731340v2v.LIZ(this.LJI, "a:s_un_read_group_owner_msg", "0");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context13);
                            Intrinsics.checkNotNullParameter(context13, "context");
                            Intrinsics.checkNotNullParameter(abstractC1859050yMu13, "session");
                            Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                            this.LJ = context13;
                            this.LJFF = abstractC1859050yMu13;
                            this.LJI = conversationG2;
                        }
                    });
                }
            }
            this.C.LIZJ(new C1859400yNT(this.itemView.getContext(), this.y, conversationG2, this.n));
            final boolean z3 = false;
            new Function0() { // from class: X.0yN4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    C1859030yMs c1859030yMs = this.a;
                    boolean z4 = z3;
                    Conversation conversation = conversationG2;
                    if (z4) {
                        c1859030yMs.C.LIZJ(new AbstractC1859420yNV(c1859030yMs.itemView.getContext(), conversation) { // from class: X.0vNH
                            public final Context LJ;

                            @Override // X.AbstractC1859420yNV
                            public final int LJ() {
                                return 53;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context);
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(conversation, "conversation");
                                this.LJ = context;
                            }

                            @Override // X.AbstractC1859420yNV
                            public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                                Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                                PlatformAbility.LIZIZ.getHostEnv().LJIILLIIL(this.LJ);
                                hintGetCallBack.invoke("");
                            }
                        });
                        return null;
                    }
                    c1859030yMs.getClass();
                    return null;
                }
            };
            if (conversationG2.isStranger() && B2CLibraConfigUtils.LIZIZ()) {
                SessionHintGenerator sessionHintGenerator14 = this.C;
                final Context context14 = this.itemView.getContext();
                final AbstractC1859050yMu abstractC1859050yMu14 = this.y;
                sessionHintGenerator14.LIZJ(new AbstractC1859420yNV(context14, conversationG2, abstractC1859050yMu14) { // from class: X.0vcf
                    public final Conversation LJ;

                    @Override // X.AbstractC1859420yNV
                    public final int LJ() {
                        return 44;
                    }

                    @Override // X.AbstractC1859420yNV
                    public final Set<C1753490vce> LIZ() {
                        if (C1859750yO2.LIZIZ(this.LJ.getLastMessage())) {
                            return null;
                        }
                        return SetsKt__SetsKt.mutableSetOf(new C1753490vce(10, false));
                    }

                    @Override // X.AbstractC1859420yNV
                    public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                        if (!ConversationExtKt.LJLL(this.LJ)) {
                            hintGetCallBack.invoke("");
                            return;
                        }
                        String strLIZ = C1859750yO2.LIZ(this.LJ.getLastMessage(), false);
                        if (strLIZ != null && strLIZ.length() != 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLIZ);
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), 0, strLIZ.length(), 33);
                            hintGetCallBack.invoke(spannableStringBuilder);
                            return;
                        }
                        hintGetCallBack.invoke("");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context14);
                        Intrinsics.checkNotNullParameter(context14, "context");
                        Intrinsics.checkNotNullParameter(abstractC1859050yMu14, "session");
                        Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                        this.LJ = conversationG2;
                    }
                });
            }
            if (conversationG2.isSingleChat() && SingleAIDoubleHelper.LJFF(conversationG2)) {
                SessionHintGenerator sessionHintGenerator15 = this.C;
                final Context context15 = this.itemView.getContext();
                final AbstractC1859050yMu abstractC1859050yMu15 = this.y;
                final SmartImageView smartImageView2 = this.o;
                final AppCompatTextView appCompatTextView2 = this.n;
                sessionHintGenerator15.LIZJ(new C1859360yNP(context15, abstractC1859050yMu15, conversationG2, smartImageView2, appCompatTextView2) { // from class: X.0yNQ
                    @Override // X.C1859360yNP, X.AbstractC1859420yNV
                    public final int LJ() {
                        return 52;
                    }

                    @Override // X.C1859360yNP, X.AbstractC1859420yNV
                    public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                        Conversation conversation;
                        Conversation conversation2;
                        Message lastMessage;
                        Message lastMessage2;
                        Conversation conversation3;
                        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                        CharSequence charSequence = "";
                        if (SingleAIDoubleHelper.LJIIIIZZ(this.LJI)) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if ((((Number) IMSingleAIDoubleSetting.LIZ.getValue()).intValue() & 1) == 1 && (conversation3 = this.LJI) != null) {
                                long unreadCount = conversation3.getUnreadCount();
                                if (unreadCount > 0) {
                                    String string = this.LJ.getString(R.string.__res_0x7f114ae4, Long.valueOf(unreadCount));
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    spannableStringBuilder.append((CharSequence) string);
                                }
                            }
                            CharSequence charSequenceLJIIIIZZ = LJIIIIZZ();
                            if (charSequenceLJIIIIZZ != null) {
                                charSequence = charSequenceLJIIIIZZ;
                            }
                            spannableStringBuilder.append(charSequence);
                            hintGetCallBack.invoke(spannableStringBuilder);
                            return;
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        if (IMSingleAIDoubleSetting.LIZ() && (((conversation = this.LJI) == null || (lastMessage2 = conversation.getLastMessage()) == null || !lastMessage2.isSelf()) && (conversation2 = this.LJI) != null && (lastMessage = conversation2.getLastMessage()) != null && C1709040uSx.LJIIJJI(lastMessage))) {
                            spannableStringBuilder2.append((CharSequence) this.LJ.getString(R.string.__res_0x7f114ae3));
                        }
                        CharSequence charSequenceLJIIIIZZ2 = LJIIIIZZ();
                        if (charSequenceLJIIIIZZ2 != null) {
                            charSequence = charSequenceLJIIIIZZ2;
                        }
                        spannableStringBuilder2.append(charSequence);
                        hintGetCallBack.invoke(spannableStringBuilder2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context15, abstractC1859050yMu15, conversationG2, smartImageView2, appCompatTextView2);
                        Intrinsics.checkNotNullParameter(context15, "context");
                        Intrinsics.checkNotNullParameter(abstractC1859050yMu15, "session");
                        Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                        Intrinsics.checkNotNullParameter(smartImageView2, "sessionIcon");
                        Intrinsics.checkNotNullParameter(appCompatTextView2, "sessionTextView");
                    }
                });
            }
            if (z) {
                SessionHintGenerator sessionHintGenerator16 = this.C;
                final Context context16 = this.itemView.getContext();
                final AbstractC1859050yMu abstractC1859050yMu16 = this.y;
                sessionHintGenerator16.LIZJ(new AbstractC1859420yNV(context16, conversationG2, abstractC1859050yMu16) { // from class: X.0vV0
                    public final AbstractC1859050yMu LJ;
                    public final Conversation LJFF;

                    @Override // X.AbstractC1859420yNV
                    public final int LJ() {
                        return 14;
                    }

                    @Override // X.AbstractC1859420yNV
                    public final void LJFF() {
                        super.LJFF();
                        AbstractC1859050yMu abstractC1859050yMu17 = this.LJ;
                        if (abstractC1859050yMu17 instanceof C1747190vSU) {
                            ((C1747190vSU) abstractC1859050yMu17).H = false;
                        }
                    }

                    @Override // X.AbstractC1859420yNV
                    public final Set<C1753490vce> LIZ() {
                        return SetsKt__SetsKt.mutableSetOf(new C1753490vce(13, false), new C1753490vce(10, false));
                    }

                    @Override // X.AbstractC1859420yNV
                    public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        List<Message> unreadSelfMentionedMessages = this.LJFF.getUnreadSelfMentionedMessages();
                        if (unreadSelfMentionedMessages != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : unreadSelfMentionedMessages) {
                                if (!((Message) obj).isRecalled()) {
                                    arrayList.add(obj);
                                }
                            }
                            boolean z4 = true;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                AbstractC1859050yMu abstractC1859050yMu17 = this.LJ;
                                if (abstractC1859050yMu17 instanceof C1747190vSU) {
                                    C1747190vSU c1747190vSU = (C1747190vSU) abstractC1859050yMu17;
                                    if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                                        z4 = false;
                                        c1747190vSU.H = z4;
                                    } else {
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            if (((Message) it.next()).isBeenBatchMentioned()) {
                                                break;
                                            }
                                        }
                                        z4 = false;
                                        c1747190vSU.H = z4;
                                    }
                                }
                                String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114212);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                spannableStringBuilder.append((CharSequence) string);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), 0, spannableStringBuilder.length(), 33);
                            }
                        }
                        hintGetCallBack.invoke(spannableStringBuilder);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context16);
                        Intrinsics.checkNotNullParameter(context16, "context");
                        Intrinsics.checkNotNullParameter(abstractC1859050yMu16, "session");
                        Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                        this.LJ = abstractC1859050yMu16;
                        this.LJFF = conversationG2;
                    }
                });
                SessionHintGenerator sessionHintGenerator17 = this.C;
                final Context context17 = this.itemView.getContext();
                final AbstractC1859050yMu abstractC1859050yMu17 = this.y;
                sessionHintGenerator17.LIZJ(new AbstractC1859420yNV(context17, abstractC1859050yMu17) { // from class: X.0yNK
                    public final Context LJ;
                    public final AbstractC1859050yMu LJFF;

                    @Override // X.AbstractC1859420yNV
                    public final int LJ() {
                        return 21;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context17);
                        Intrinsics.checkNotNullParameter(context17, "context");
                        Intrinsics.checkNotNullParameter(abstractC1859050yMu17, "session");
                        this.LJ = context17;
                        this.LJFF = abstractC1859050yMu17;
                    }

                    @Override // X.AbstractC1859420yNV
                    public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                        LiveGroupData liveGroupData = (LiveGroupData) ((Map) IMSongGroupLiveHintManager.LJIIIIZZ.getValue()).get(this.LJFF.LJIIZILJ());
                        String strLJIIZILJ = this.LJFF.LJIIZILJ();
                        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "getSessionID(...)");
                        Conversation conversationLIZIZ = C1754620veT.LIZ(strLJIIZILJ).LIZIZ();
                        if (liveGroupData != null && liveGroupData.getLiveCount() > 0 && conversationLIZIZ != null && IMSongGroupLiveHintManager.LIZJ(conversationLIZIZ)) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            String string = this.LJ.getString(R.string.__res_0x7f114b1e, String.valueOf(liveGroupData.getLiveCount()));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            spannableStringBuilder.append((CharSequence) "[icon]");
                            spannableStringBuilder.append((CharSequence) string);
                            spannableStringBuilder.setSpan(new C2190708bO(this.LJ, R.drawable.im_ic_song_group_hint), 0, 6, 33);
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LJ, R.color.__res_0x7f060187)), 6, spannableStringBuilder.length(), 33);
                            hintGetCallBack.invoke(spannableStringBuilder);
                            return;
                        }
                        hintGetCallBack.invoke(null);
                    }
                });
                if (zLJIILIIL) {
                    SessionHintGenerator sessionHintGenerator18 = this.C;
                    final Context context18 = this.itemView.getContext();
                    final AbstractC1859050yMu abstractC1859050yMu18 = this.y;
                    sessionHintGenerator18.LIZJ(new AbstractC1859420yNV(context18, conversationG2, abstractC1859050yMu18) { // from class: X.0v2y
                        public final Context LJ;
                        public final AbstractC1859050yMu LJFF;
                        public final Conversation LJI;
                        public final Lazy LJII;

                        @Override // X.AbstractC1859420yNV
                        public final int LJ() {
                            return 3;
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LIZLLL() {
                            AbstractC1859050yMu abstractC1859050yMu19 = this.LJFF;
                            if (abstractC1859050yMu19 instanceof C1747190vSU) {
                                ((C1747190vSU) abstractC1859050yMu19).C = true;
                            }
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LJFF() {
                            C1747190vSU c1747190vSU;
                            super.LJFF();
                            AbstractC1859050yMu abstractC1859050yMu19 = this.LJFF;
                            if ((abstractC1859050yMu19 instanceof C1747190vSU) && (c1747190vSU = (C1747190vSU) abstractC1859050yMu19) != null) {
                                c1747190vSU.C = false;
                            }
                        }

                        @Override // X.AbstractC1859420yNV
                        public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                            Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                            if (ConversationExtKt.LJLJL(this.LJI)) {
                                String str = this.LJI.getLocalExt().get("a:s_un_read_group_owner_msg");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("the unReadGroupOwnerFlag value is ");
                                sb.append(str);
                                IMLog.i(StringBuilderCache.release(sb));
                                if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual(str, "0")) {
                                    LJIIIIZZ(i2, hintGetCallBack);
                                    return;
                                } else {
                                    hintGetCallBack.invoke("");
                                    return;
                                }
                            }
                            List<Message> unreadGroupOwnerMessages = this.LJI.getUnreadGroupOwnerMessages();
                            if (unreadGroupOwnerMessages != null && !unreadGroupOwnerMessages.isEmpty() && (!(unreadGroupOwnerMessages instanceof Collection) || !unreadGroupOwnerMessages.isEmpty())) {
                                Iterator<T> it = unreadGroupOwnerMessages.iterator();
                                while (it.hasNext()) {
                                    if (CommonExtKt.LJIILL((Message) it.next())) {
                                        C1731340v2v.LIZ(this.LJI, "a:s_un_read_group_owner_msg", ProfileManager.VERSION);
                                        LJIIIIZZ(i2, hintGetCallBack);
                                        return;
                                    }
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this.LJI);
                            sb2.append("setGroupOwnerAirborneHint: isEmpty(unreadGroupOwnerMsgList) ");
                            IMLog.i("AirborneSessionHint", StringBuilderCache.release(sb2));
                            hintGetCallBack.invoke("");
                            C1731340v2v.LIZ(this.LJI, "a:s_un_read_group_owner_msg", "0");
                        }

                        public final void LJIIIIZZ(int i2, Function1<? super CharSequence, Unit> function1) {
                            if (GroupConfigsManager.LJLJJI(this.LJI) && this.LJFF.LJJ() == 20) {
                                AbstractC1859050yMu abstractC1859050yMu19 = this.LJFF;
                                Intrinsics.checkNotNull(abstractC1859050yMu19, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession");
                                if (abstractC1859050yMu19.LJJIJIL() && this.LJI.isMute()) {
                                    Conversation conversation = this.LJI;
                                    Intrinsics.checkNotNullParameter(conversation, "<this>");
                                    if (!Intrinsics.areEqual(((LinkedHashMap) ConversationExtKt.LJJLJ(conversation)).get("send_by_group_owner"), ProfileManager.VERSION)) {
                                        function1.invoke("");
                                        return;
                                    }
                                }
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (C397250Fb6.LIZLLL(this.LJI) && this.LJI.getCoreInfo() != null && this.LJI.getCoreInfo().getOwner() != C568800MCl.LIZLLL()) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("conversation:");
                                sb.append(this.LJI.getConversationId());
                                sb.append(" now ");
                                sb.append(jCurrentTimeMillis);
                                IMLog.LIZIZ("AirborneSessionHint", StringBuilderCache.release(sb));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("conversation:");
                                sb2.append(this.LJI.getConversationId());
                                sb2.append(" hintShowInterval ");
                                sb2.append(((Number) this.LJII.getValue()).intValue());
                                IMLog.LIZIZ("AirborneSessionHint", StringBuilderCache.release(sb2));
                                if (((Number) this.LJII.getValue()).intValue() > 0) {
                                    C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                                    String conversationId = this.LJI.getConversationId();
                                    Keva keva = c1754050vdYLJ.LIZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("key_airborne_hint_show_prefix_");
                                    sb3.append(conversationId);
                                    long j = keva.getLong(StringBuilderCache.release(sb3), 0L);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("conversation:");
                                    sb4.append(this.LJI.getConversationId());
                                    sb4.append(" lastShowTime ");
                                    sb4.append(j);
                                    IMLog.LIZIZ("AirborneSessionHint", StringBuilderCache.release(sb4));
                                    if (jCurrentTimeMillis - j > ((Number) this.LJII.getValue()).intValue() * 1000) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("conversation:");
                                        sb5.append(this.LJI.getConversationId());
                                        sb5.append(" needShowHint true");
                                        IMLog.LIZIZ("AirborneSessionHint", StringBuilderCache.release(sb5));
                                    } else {
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("conversation:");
                                        sb6.append(this.LJI.getConversationId());
                                        sb6.append(" needShowHint false");
                                        IMLog.LIZIZ("AirborneSessionHint", StringBuilderCache.release(sb6));
                                        function1.invoke("");
                                        return;
                                    }
                                }
                                Conversation conversation2 = this.LJI;
                                Intrinsics.checkNotNullParameter(conversation2, "conversation");
                                String strLJFF = C579200Mgt.LJFF(conversation2, "session.content.airborne", null);
                                if (strLJFF == null) {
                                    strLJFF = "";
                                }
                                if (strLJFF.length() > 0) {
                                    Resources resources = this.LJ.getResources();
                                    Object[] objArr = new Object[1];
                                    if (!TextUtils.isEmpty(strLJFF) && strLJFF.length() > 7) {
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        String strSubstring = strLJFF.substring(0, 7);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        sb7.append(strSubstring);
                                        sb7.append("...");
                                        strLJFF = StringBuilderCache.release(sb7);
                                    }
                                    objArr[0] = strLJFF;
                                    spannableStringBuilder.append((CharSequence) resources.getString(R.string.__res_0x7f1137f9, objArr)).setSpan(new ForegroundColorSpan(i2), 0, spannableStringBuilder.length(), 33);
                                    function1.invoke(spannableStringBuilder);
                                    return;
                                }
                                function1.invoke("");
                                return;
                            }
                            function1.invoke("");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context18);
                            Intrinsics.checkNotNullParameter(context18, "context");
                            Intrinsics.checkNotNullParameter(abstractC1859050yMu18, "session");
                            Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                            this.LJ = context18;
                            this.LJFF = abstractC1859050yMu18;
                            this.LJI = conversationG2;
                            this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(335));
                        }
                    });
                }
                SessionHintGenerator sessionHintGenerator19 = this.C;
                final Context context19 = this.itemView.getContext();
                final AbstractC1859050yMu abstractC1859050yMu19 = this.y;
                sessionHintGenerator19.LIZJ(new AbstractC1859420yNV(context19, conversationG2, abstractC1859050yMu19) { // from class: X.0vca
                    public final Context LJ;
                    public final Conversation LJFF;

                    @Override // X.AbstractC1859420yNV
                    public final int LJ() {
                        return 13;
                    }

                    @Override // X.AbstractC1859420yNV
                    public final Set<C1753490vce> LIZ() {
                        return SetsKt__SetsKt.mutableSetOf(new C1753490vce(10, false));
                    }

                    /* JADX WARN: Removed duplicated region for block: B:24:0x008b  */
                    @Override // X.AbstractC1859420yNV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZIZ(int r14, kotlin.jvm.functions.Function1<? super java.lang.CharSequence, kotlin.Unit> r15) throws java.lang.NumberFormatException {
                        /*
                            r13 = this;
                            java.lang.String r0 = "hintGetCallBack"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                            android.text.SpannableStringBuilder r5 = new android.text.SpannableStringBuilder
                            r5.<init>()
                            X.0vcZ r0 = X.C1838770xqC.LIZIZ
                            com.bytedance.im.core.model.Conversation r9 = r13.LJFF
                            r0.getClass()
                            r4 = 0
                            if (r9 == 0) goto Leb
                            com.bytedance.im.core.model.ConversationCoreInfo r0 = r9.getCoreInfo()
                            r8 = 0
                            if (r0 == 0) goto Leb
                            java.lang.String r0 = r0.getNotice()
                            if (r0 == 0) goto Leb
                            int r0 = r0.length()
                            if (r0 == 0) goto Leb
                            com.ss.android.ugc.aweme.im.sdk.group.model.GroupAnnouncementExtra r12 = X.C1753440vcZ.LIZ(r9)
                            if (r12 == 0) goto Leb
                            com.bytedance.im.core.model.ConversationSettingInfo r0 = r9.getSettingInfo()
                            java.lang.String r7 = "a:s_last_read_group_notice_time"
                            if (r0 == 0) goto L57
                            java.util.Map r0 = r0.getExt()
                            if (r0 == 0) goto L57
                            java.lang.Object r0 = r0.get(r7)
                            java.lang.String r0 = (java.lang.String) r0
                            if (r0 == 0) goto L57
                            long r2 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L48
                            goto L59
                        L48:
                            r6 = move-exception
                            java.lang.String r3 = "java/lang/Exception"
                            java.lang.String r2 = "1"
                            java.lang.String r1 = "c.s.a.u.aw.i.sd.gr.ut.gro15"
                            java.lang.String r0 = "hasUnReadGroupAnnouncement"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r3, r2)
                            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r6)
                        L57:
                            r2 = -1
                        L59:
                            java.lang.String r1 = r9.getLocalKV(r7)
                            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r7 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_ANNOUNCE_HINT
                            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "hasUnReadGroupAnnouncement lastReadTimeLocal（"
                            r6.append(r0)
                            r6.append(r1)
                            java.lang.String r0 = "） , updateTime("
                            r6.append(r0)
                            long r0 = r12.getUpdateTime()
                            r6.append(r0)
                            r9 = 41
                            r6.append(r9)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)
                            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r7, r0, r8)
                            long r10 = r12.getUpdateTime()
                            int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                            if (r0 >= 0) goto Leb
                            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "hasUnReadGroupAnnouncement lastReadTime（"
                            r6.append(r0)
                            r6.append(r2)
                            java.lang.String r0 = "） < updateTime("
                            r6.append(r0)
                            long r0 = r12.getUpdateTime()
                            r6.append(r0)
                            r6.append(r9)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)
                            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r7, r0, r8)
                            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                            r0 = 91
                            r2.append(r0)
                            android.content.Context r0 = X.C1740710vI2.LIZJ()
                            android.content.res.Resources r1 = r0.getResources()
                            r0 = 2131825158(0x7f111206, float:1.9283164E38)
                            java.lang.String r0 = r1.getString(r0)
                            r2.append(r0)
                            r0 = 93
                            r2.append(r0)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                            r5.append(r0)
                            android.text.style.ForegroundColorSpan r2 = new android.text.style.ForegroundColorSpan
                            android.content.Context r1 = r13.LJ
                            r0 = 2131100056(0x7f060198, float:1.7812483E38)
                            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
                            r2.<init>(r0)
                            int r1 = r5.length()
                            r0 = 33
                            r5.setSpan(r2, r4, r1, r0)
                        Leb:
                            r15.invoke(r5)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1753450vca.LIZIZ(int, kotlin.jvm.functions.Function1):void");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context19);
                        Intrinsics.checkNotNullParameter(context19, "context");
                        Intrinsics.checkNotNullParameter(abstractC1859050yMu19, "session");
                        Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                        this.LJ = context19;
                        this.LJFF = conversationG2;
                    }
                });
            }
            SessionHintGenerator sessionHintGenerator20 = this.C;
            final Context context20 = this.itemView.getContext();
            final AbstractC1859050yMu abstractC1859050yMu20 = this.y;
            final AppCompatTextView appCompatTextView3 = this.n;
            sessionHintGenerator20.LIZJ(new AbstractC1859420yNV(context20, abstractC1859050yMu20, conversationG2, appCompatTextView3) { // from class: X.0yNO
                public final Context LJ;
                public final AbstractC1859050yMu LJFF;
                public final Conversation LJI;
                public final AppCompatTextView LJII;

                @Override // X.AbstractC1859420yNV
                public final int LJ() {
                    return 15;
                }

                @Override // X.AbstractC1859420yNV
                public final Set<C1753490vce> LIZ() {
                    return SetsKt__SetsKt.mutableSetOf(new C1753490vce(11, true));
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
                @Override // X.AbstractC1859420yNV
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(int r6, kotlin.jvm.functions.Function1<? super java.lang.CharSequence, kotlin.Unit> r7) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "hintGetCallBack"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        com.bytedance.im.core.model.Conversation r0 = r5.LJI
                        com.bytedance.im.core.model.Message r0 = r0.getLastMessage()
                        if (r0 == 0) goto L4b
                        com.google.gson.Gson r0 = X.C1743770vMy.LIZ
                        com.bytedance.im.core.model.Conversation r0 = r5.LJI
                        long r3 = X.C1743770vMy.LJFF(r0)
                        com.bytedance.im.core.model.Conversation r0 = r5.LJI
                        com.bytedance.im.core.model.Message r0 = r0.getLastMessage()
                        long r1 = r0.getCreatedAt()
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 <= 0) goto L4b
                        X.0xqJ r0 = X.C1838840xqJ.LIZIZ
                        X.0y6W r1 = r0.LIZJ()
                        X.0yMu r0 = r5.LJFF
                        java.lang.String r0 = r0.LJIIZILJ()
                        boolean r0 = r1.LIZIZ(r0)
                        if (r0 != 0) goto L4b
                        X.0yMu r1 = r5.LJFF
                        com.bytedance.im.core.model.Conversation r0 = r5.LJI
                        java.lang.CharSequence r2 = X.C1743770vMy.LJI(r1, r0)
                        java.util.regex.Pattern r0 = X.C1860740yPd.LIZ
                        androidx.appcompat.widget.AppCompatTextView r1 = r5.LJII
                        android.content.Context r0 = r5.LJ
                        java.lang.CharSequence r0 = X.C1860740yPd.LIZ(r1, r2, r0)
                    L47:
                        r7.invoke(r0)
                        return
                    L4b:
                        java.lang.String r0 = ""
                        goto L47
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1859350yNO.LIZIZ(int, kotlin.jvm.functions.Function1):void");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context20);
                    Intrinsics.checkNotNullParameter(context20, "context");
                    Intrinsics.checkNotNullParameter(abstractC1859050yMu20, "session");
                    Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                    Intrinsics.checkNotNullParameter(appCompatTextView3, "sessionTextView");
                    this.LJ = context20;
                    this.LJFF = abstractC1859050yMu20;
                    this.LJI = conversationG2;
                    this.LJII = appCompatTextView3;
                }
            });
            SessionHintGenerator sessionHintGenerator21 = this.C;
            final Context context21 = this.itemView.getContext();
            final AbstractC1859050yMu abstractC1859050yMu21 = this.y;
            final SmartImageView smartImageView3 = this.o;
            final AppCompatTextView appCompatTextView4 = this.n;
            sessionHintGenerator21.LIZJ(new C1859360yNP(context21, abstractC1859050yMu21, conversationG2, smartImageView3, appCompatTextView4) { // from class: X.0yNN
                @Override // X.C1859360yNP, X.AbstractC1859420yNV
                public final int LJ() {
                    return 5;
                }

                @Override // X.C1859360yNP, X.AbstractC1859420yNV
                public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                    boolean z4;
                    Conversation conversation;
                    Message lastMessage;
                    Conversation conversation2;
                    Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (this.LJFF.LJJII() > 0) {
                        if (GroupConfigsManager.LJLJJI(this.LJI) && this.LJFF.LJJIJIL() && (conversation2 = this.LJI) != null && conversation2.isMute() && this.LJI.getUnreadSkipMuteCount() > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        Conversation conversation3 = this.LJI;
                        if (conversation3 != null && conversation3.isMute() && !z4 && this.LJFF.LJJII() > 0 && this.LJFF.LJJ() == 20) {
                            AbstractC1859050yMu abstractC1859050yMu22 = this.LJFF;
                            Intrinsics.checkNotNull(abstractC1859050yMu22, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession");
                            if (abstractC1859050yMu22.LJJIJIL() && this.LJI.isMute() && (conversation = this.LJI) != null && (lastMessage = conversation.getLastMessage()) != null && !lastMessage.isSelf()) {
                                if (this.LJI.getUnreadCount() > 999) {
                                    spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114216, 999));
                                } else {
                                    spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114216, Integer.valueOf(this.LJFF.LJJII())));
                                }
                            }
                        }
                        CharSequence charSequenceLJIIIIZZ = LJIIIIZZ();
                        if (charSequenceLJIIIIZZ == null) {
                            charSequenceLJIIIIZZ = "";
                        }
                        spannableStringBuilder.append(charSequenceLJIIIIZZ);
                    }
                    hintGetCallBack.invoke(spannableStringBuilder);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context21, abstractC1859050yMu21, conversationG2, smartImageView3, appCompatTextView4);
                    Intrinsics.checkNotNullParameter(context21, "context");
                    Intrinsics.checkNotNullParameter(abstractC1859050yMu21, "session");
                    Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                    Intrinsics.checkNotNullParameter(smartImageView3, "sessionIcon");
                    Intrinsics.checkNotNullParameter(appCompatTextView4, "sessionTextView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context21, R.color.__res_0x7f0600fd);
                }
            });
            SessionHintGenerator sessionHintGenerator22 = this.C;
            final Context context22 = this.itemView.getContext();
            final AbstractC1859050yMu abstractC1859050yMu22 = this.y;
            final AppCompatTextView appCompatTextView5 = this.n;
            sessionHintGenerator22.LIZJ(new AbstractC1859420yNV(context22, abstractC1859050yMu22, appCompatTextView5) { // from class: X.0yNE
                @Override // X.AbstractC1859420yNV
                public final int LJ() {
                    return 30;
                }

                @Override // X.AbstractC1859420yNV
                public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                    Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                    hintGetCallBack.invoke(null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context22);
                    Intrinsics.checkNotNullParameter(context22, "context");
                    Intrinsics.checkNotNullParameter(abstractC1859050yMu22, "session");
                    Intrinsics.checkNotNullParameter(appCompatTextView5, "contentTextView");
                }
            });
            if (ImSceneSayHelloExperiment.LIZ()) {
                SessionHintGenerator sessionHintGenerator23 = this.C;
                final Context context23 = this.itemView.getContext();
                final AbstractC1859050yMu abstractC1859050yMu23 = this.y;
                sessionHintGenerator23.LIZJ(new AbstractC1859420yNV(context23, conversationG2, abstractC1859050yMu23) { // from class: X.0vEx
                    public final AbstractC1859050yMu LJ;
                    public final Conversation LJFF;

                    @Override // X.AbstractC1859420yNV
                    public final int LJ() {
                        return 36;
                    }

                    @Override // X.AbstractC1859420yNV
                    public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                        SystemContent systemContent;
                        String tips;
                        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                        String str = "";
                        if (!(this.LJ instanceof ChatSession)) {
                            hintGetCallBack.invoke("");
                            return;
                        }
                        Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
                        boolean zLJI = ImSceneSayHelloHelper.LJI(this.LJFF);
                        Message lastMessage = this.LJFF.getLastMessage();
                        if (zLJI && ImSceneSayHelloHelper.LJIIIZ(lastMessage)) {
                            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(lastMessage, true);
                            if ((baseContentLJLIL instanceof SystemContent) && (systemContent = (SystemContent) baseContentLJLIL) != null && (tips = systemContent.getTips()) != null) {
                                str = tips;
                            }
                            hintGetCallBack.invoke(str);
                            return;
                        }
                        hintGetCallBack.invoke("");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context23);
                        Intrinsics.checkNotNullParameter(context23, "context");
                        Intrinsics.checkNotNullParameter(abstractC1859050yMu23, "session");
                        Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                        this.LJ = abstractC1859050yMu23;
                        this.LJFF = conversationG2;
                    }
                });
            }
            SessionHintGenerator sessionHintGenerator24 = this.C;
            final Context context24 = this.itemView.getContext();
            final AbstractC1859050yMu abstractC1859050yMu24 = this.y;
            final SmartImageView smartImageView4 = this.o;
            final AppCompatTextView appCompatTextView6 = this.n;
            sessionHintGenerator24.LIZJ(new C1859360yNP(context24, abstractC1859050yMu24, conversationG2, smartImageView4, appCompatTextView6) { // from class: X.0yNM
                @Override // X.C1859360yNP, X.AbstractC1859420yNV
                public final int LJ() {
                    return 7;
                }

                @Override // X.C1859360yNP, X.AbstractC1859420yNV
                public final Set<C1753490vce> LIZ() {
                    return SetsKt__SetsKt.mutableSetOf(new C1753490vce(11, true));
                }

                @Override // X.C1859360yNP, X.AbstractC1859420yNV
                public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                    Message lastMessage;
                    Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LJFF.LJIIZILJ());
                    if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null && ((this.LJFF.LJJ() == 0 && System.currentTimeMillis() - C1750780vYH.LIZ(lastMessage) < 1800000) || (this.LJFF.LJJ() == 20 && System.currentTimeMillis() - C1750780vYH.LIZ(lastMessage) < UserActiveStatusConfigSettings.LIZ().LIZLLL() * 1000))) {
                        hintGetCallBack.invoke(LJIIIIZZ());
                    } else {
                        hintGetCallBack.invoke("");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context24, abstractC1859050yMu24, conversationG2, smartImageView4, appCompatTextView6);
                    Intrinsics.checkNotNullParameter(context24, "context");
                    Intrinsics.checkNotNullParameter(abstractC1859050yMu24, "session");
                    Intrinsics.checkNotNullParameter(conversationG2, "conversation");
                    Intrinsics.checkNotNullParameter(smartImageView4, "sessionIcon");
                    Intrinsics.checkNotNullParameter(appCompatTextView6, "sessionTextView");
                }
            });
            SessionHintGenerator sessionHintGenerator25 = this.C;
            final Context context25 = this.itemView.getContext();
            final AbstractC1859050yMu abstractC1859050yMu25 = this.y;
            final SessionListUserActiveViewModel sessionListUserActiveViewModel = this.L;
            sessionHintGenerator25.LIZJ(new AbstractC1859420yNV(context25, abstractC1859050yMu25, sessionListUserActiveViewModel) { // from class: X.0vfG
                public final AbstractC1859050yMu LJ;
                public final SessionListUserActiveViewModel LJFF;

                @Override // X.AbstractC1859420yNV
                public final int LJ() {
                    return 8;
                }

                @Override // X.AbstractC1859420yNV
                public final void LJFF() {
                    super.LJFF();
                }

                @Override // X.AbstractC1859420yNV
                public final void LIZIZ(int i2, Function1<? super CharSequence, Unit> hintGetCallBack) {
                    String toastContent;
                    Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
                    if (!C568800MCl.LJ()) {
                        return;
                    }
                    int iLJJ = this.LJ.LJJ();
                    if (iLJJ != 0) {
                        if (iLJJ != 20) {
                            hintGetCallBack.invoke("");
                            return;
                        }
                        SessionListUserActiveViewModel sessionListUserActiveViewModel2 = this.LJFF;
                        String strLJIIZILJ = this.LJ.LJIIZILJ();
                        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "getSessionID(...)");
                        GroupActiveInfo groupActiveInfoAl1 = sessionListUserActiveViewModel2.al1(strLJIIZILJ);
                        if (groupActiveInfoAl1 != null) {
                            groupActiveInfoAl1.getOnline();
                            toastContent = groupActiveInfoAl1.getToastContent();
                        } else {
                            toastContent = null;
                        }
                        SessionListUserActiveViewModel sessionListUserActiveViewModel3 = this.LJFF;
                        String strLJIIZILJ2 = this.LJ.LJIIZILJ();
                        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ2, "getSessionID(...)");
                        GroupActiveInfo groupActiveInfoAl12 = sessionListUserActiveViewModel3.al1(strLJIIZILJ2);
                        if (groupActiveInfoAl12 != null) {
                            Integer activeType = groupActiveInfoAl12.getActiveType();
                            int value = ActiveType.GROUP_MEMBER_ACTIVE.getValue();
                            if (activeType != null && activeType.intValue() == value) {
                                hintGetCallBack.invoke(null);
                                return;
                            }
                        }
                        hintGetCallBack.invoke(toastContent);
                        return;
                    }
                    SessionListUserActiveViewModel sessionListUserActiveViewModel4 = this.LJFF;
                    String strLJIIZILJ3 = this.LJ.LJIIZILJ();
                    Intrinsics.checkNotNullExpressionValue(strLJIIZILJ3, "getSessionID(...)");
                    AbstractC1859050yMu abstractC1859050yMu26 = this.LJ;
                    Intrinsics.checkNotNull(abstractC1859050yMu26, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession");
                    Long lCl1 = sessionListUserActiveViewModel4.cl1(((ChatSession) abstractC1859050yMu26).LJJZZIII(), strLJIIZILJ3);
                    if (lCl1 == null) {
                        lCl1 = 0L;
                    }
                    hintGetCallBack.invoke(UserActiveStatusManager.LJJIFFI(lCl1.longValue()).getSecond());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context25);
                    Intrinsics.checkNotNullParameter(context25, "context");
                    Intrinsics.checkNotNullParameter(abstractC1859050yMu25, "session");
                    Intrinsics.checkNotNullParameter(sessionListUserActiveViewModel, "mActiveViewModel");
                    this.LJ = abstractC1859050yMu25;
                    this.LJFF = sessionListUserActiveViewModel;
                }
            });
            this.C.LIZJ(new C1859360yNP(this.itemView.getContext(), this.y, conversationG2, this.o, this.n));
            this.C.LIZJ(new ReadStateSessionHint(this.itemView.getContext(), this.y, this.f3827m));
            SessionHintGenerator sessionHintGenerator26 = this.C;
            Context context26 = this.itemView.getContext();
            AbstractC1859050yMu abstractC1859050yMu26 = this.y;
            DmtTextView dmtTextView = this.I;
            if (IMMsgTabUIOptExp.LIZ() && TextUtils.equals(this.f3831X, "stranger")) {
                z2 = true;
            } else {
                z2 = false;
            }
            sessionHintGenerator26.LIZJ(new C1859260yNF(context26, abstractC1859050yMu26, dmtTextView, z2));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initNewSessionHint conversation == null :");
            sb.append(this.y.LJIIZILJ());
            IMLog.LIZ(StringBuilderCache.release(sb));
            this.y.getClass();
        }
        C2();
        if (this.f3829J != null) {
            ImageView imageView = this.K;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (((Boolean) B2CLibraConfigUtils.LIZ.getValue()).booleanValue() && (abstractC1859050yMu instanceof C1754790vek)) {
                ((ChatSession) abstractC1859050yMu).LJJZ(new InterfaceC1754890veu() { // from class: X.0yN0
                    @Override // X.InterfaceC1754890veu
                    public final void LIZ(IMUser iMUser) {
                        C1859030yMs c1859030yMs = this.LIZ;
                        c1859030yMs.getClass();
                        Triple tripleLIZJ = ServiceChatManager.LIZJ(iMUser);
                        if (tripleLIZJ.getThird() != null) {
                            c1859030yMs.F2().setVisibility(0);
                            c1859030yMs.F2().setImageResource(((Integer) tripleLIZJ.getThird()).intValue());
                        } else {
                            c1859030yMs.F2().setVisibility(8);
                        }
                    }
                });
            }
        }
        this.f3828t.setVisibility(0);
        if (!(abstractC1859050yMu instanceof C1754790vek)) {
            this.f3828t.setVisibility(8);
        }
        t2();
        I2();
    }

    public C1859030yMs(View view, C0B7U c0b7u, String str) {
        super(view, c0b7u);
        this.P = UnitUtils.dp2px(2.0d);
        this.Q = UnitUtils.dp2px(3.0d);
        UnitUtils.dp2px(3.0d);
        this.W = false;
        this.f3832Y = true;
        this.f3831X = str;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4l4_res_0x7f0ac68f);
        this.G = imageView;
        this.H = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4o4_res_0x7f0ac707);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4o6_res_0x7f0ac709);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xe8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vx1);
        this.I = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0j8_res_0x7f0aad00);
        this.V = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.beh);
        this.f3829J = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_h);
        this.L = C504990JkU.LIZ((FragmentActivity) view.getContext());
        this.M = new AObjectS173S0100000_36(this, 122);
        this.R = (SessionListMsgReadStateViewModel) ViewModelProviders.of((FragmentActivity) view.getContext()).get(SessionListMsgReadStateViewModel.class);
        this.S = new AObjectS173S0100000_36(this, 123);
        FragmentActivity fragmentActivity = (FragmentActivity) view.getContext();
        int i = IMSongGroupLiveViewModel.d;
        this.T = C504980JkT.LIZ(fragmentActivity);
        this.U = new AObjectS173S0100000_36(this, 124);
        String str2 = C1720520ulT.LIZ;
        C1720520ulT.LJ(4.0f, imageView);
    }
}
