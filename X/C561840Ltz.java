package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Ltz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561840Ltz extends LinearLayout {
    public final AvatarImageView a;
    public final DuxTextView b;
    public Message c;
    public C1703070uJK d;
    public int e;

    public final void setRequestMaxWidth(int i) {
        this.e = i;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C561840Ltz(Context context) {
        int i;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (ImThreadConfigsSetting.LIZ()) {
            i = R.layout.__res_0x7f0d1bac;
        } else {
            i = R.layout.__res_0x7f0d1bab;
        }
        LinearLayout.inflate(context, i, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.ThreadExternalMsgItemView", "com_ss_android_ugc_aweme_im_sdk_chat_view_ThreadExternalMsgItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(IMUser iMUser) {
        C555440Ljf c555440Ljf = new C555440Ljf(this.a);
        c555440Ljf.LIZ("cause_ThreadExternalMsgListViewHolder-bindAvatar");
        c555440Ljf.LIZ.setUrlModel(iMUser.getAvatarThumb());
        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        c555440Ljf.LIZ.LJJI = true;
        Context context = this.a.getContext();
        C1703070uJK c1703070uJK = this.d;
        C1703070uJK c1703070uJK2 = null;
        if (c1703070uJK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curConfig");
            c1703070uJK = null;
        }
        c555440Ljf.LIZ.LJJIIZ = context.getDrawable(c1703070uJK.LJII);
        Context context2 = this.a.getContext();
        C1703070uJK c1703070uJK3 = this.d;
        if (c1703070uJK3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curConfig");
        } else {
            c1703070uJK2 = c1703070uJK3;
        }
        Drawable drawable = context2.getDrawable(c1703070uJK2.LJII);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIJ = drawable;
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    @Subscribe
    public final void onUserUpdate(C1853250yDY event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        IMUser iMUser = event.LIZJ;
        if (iMUser != null && (uid = iMUser.getUid()) != null && uid.length() != 0) {
            Message message = null;
            if (!false) {
                String uid2 = iMUser.getUid();
                Message message2 = this.c;
                if (message2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("curMessage");
                    message2 = null;
                }
                if (StringsKt__StringsJVMKt.equals$default(uid2, String.valueOf(message2.getSender()), false, 2, null)) {
                    LIZ(iMUser);
                    Message message3 = this.c;
                    if (message3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("curMessage");
                    } else {
                        message = message3;
                    }
                    LIZIZ(message, iMUser);
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.e;
        int size = View.MeasureSpec.getSize(i);
        if (1 <= i3 && i3 < size) {
            i = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }

    public final void LIZIZ(Message message, IMUser iMUser) {
        String string;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String strLJJI = C1754270vdu.LJI().LJJI(message.getConversationId(), C1754270vdu.LIZIZ().LJLIL(message, true), message);
        if (strLJJI == null || (string = StringsKt__StringsKt.trim((CharSequence) strLJJI).toString()) == null) {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show text is empty msgId: ");
            sb.append(message.getMsgId());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        if (ImThreadConfigsSetting.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1729700v0H.LJIIJ(message, iMUser, message.getConversationId()));
            sb2.append(": ");
            String strRelease = StringBuilderCache.release(sb2);
            SpannableString spannableString = new SpannableString(strRelease);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, strRelease.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
        }
        spannableStringBuilder.append((CharSequence) string);
        this.b.setText(spannableStringBuilder);
    }
}
