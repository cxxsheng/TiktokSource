package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import X.C0XNL;
import X.C1621630sBy;
import X.InterfaceC1763306oe;
import X.InterfaceC1763606oh;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.TalkRoomFeedbackView;
import com.bytedance.android.livesdk.rank.model.TalkRoomFeedbackIssues;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes34.dex */
public final class TalkRoomFeedbackView extends ScrollView {
    public Map<Integer, View> a;
    public TalkRoomFeedbackIssues b;
    public String c;
    public final List<String> d;
    public String e;
    public InterfaceC1763306oe f;
    public InterfaceC1763606oh g;
    public TextView h;
    public final ACListenerS41S0100000_3 i;
    public final ACListenerS41S0100000_3 j;

    public final String getSelectedTag() {
        return this.c;
    }

    public final String getSelectedSubTag() {
        if (!TextUtils.isEmpty(this.e)) {
            return this.e;
        }
        Iterator it = ((ArrayList) this.d).iterator();
        String strRelease = "";
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append((String) next);
            sb.append(',');
            strRelease = StringBuilderCache.release(sb);
        }
        if (StringsKt__StringsJVMKt.endsWith$default(strRelease, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
            String strSubstring = strRelease.substring(0, strRelease.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return strRelease;
    }

    public final void setListener(InterfaceC1763606oh interfaceC1763606oh) {
        this.g = interfaceC1763606oh;
    }

    public final void setSubitemSelectCountListener(InterfaceC1763306oe callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f = callback;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setTagTitleText(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ((TextView) LIZ(R.id.zzr)).setText(content);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final TextView LIZIZ(String str) {
        TextView textView = new TextView(getContext());
        textView.setBackgroundResource(R.drawable.__res_0x7f086547);
        textView.setText(str);
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06215e));
        textView.setTextSize(1, 12.0f);
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 18.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 6.0f);
        textView.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
        return textView;
    }

    @Override // android.widget.ScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.w.TalkRoomFeedbackView", "com_bytedance_android_live_liveinteract_chatroom_chatroom_widget_TalkRoomFeedbackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TalkRoomFeedbackView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.d = new ArrayList();
        this.e = "";
        this.i = new ACListenerS41S0100000_3(this, 49);
        this.j = new ACListenerS41S0100000_3(this, 48);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d42e4, this, true);
        ((TextView) LIZ(R.id.srq)).addTextChangedListener(new TextWatcherAdapter() { // from class: X.06of
            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String string;
                if (charSequence != null && (string = charSequence.toString()) != null) {
                    TalkRoomFeedbackView talkRoomFeedbackView = this.a;
                    talkRoomFeedbackView.e = string;
                    InterfaceC1763306oe interfaceC1763306oe = talkRoomFeedbackView.f;
                    if (interfaceC1763306oe != null) {
                        interfaceC1763306oe.LIZ(talkRoomFeedbackView.c, talkRoomFeedbackView.d);
                    }
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZ(R.id.srq), new View.OnTouchListener() { // from class: X.06og
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action != 3) {
                                return false;
                            }
                        }
                    }
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                    return false;
                }
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            }
        });
    }
}
