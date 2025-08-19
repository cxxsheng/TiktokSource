package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feedback.Option;
import com.bytedance.android.live.base.model.feedback.Question;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zoz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915460Zoz extends AbstractC915350Zoo<C0B81> {
    public Map<Integer, View> b;
    public InterfaceC915550Zp8 c;
    public final C915530Zp6 d;

    @Override // X.AbstractC915350Zoo, X.InterfaceC915410Zou
    public String getSelectToast() {
        InterfaceC915550Zp8 interfaceC915550Zp8 = this.c;
        if (interfaceC915550Zp8 != null) {
            return interfaceC915550Zp8.LIZJ();
        }
        return null;
    }

    @Override // X.AbstractC915350Zoo, X.InterfaceC915410Zou
    public Long getSubQuestionId() {
        InterfaceC915550Zp8 interfaceC915550Zp8 = this.c;
        if (interfaceC915550Zp8 != null) {
            return interfaceC915550Zp8.getSubQuestionId();
        }
        return null;
    }

    @Override // X.InterfaceC915410Zou
    public final void reset() {
        InterfaceC915550Zp8 interfaceC915550Zp8 = this.c;
        if (interfaceC915550Zp8 != null) {
            interfaceC915550Zp8.LIZIZ();
        }
        this.c = null;
    }

    @Override // X.AbstractC915350Zoo
    public InterfaceC915380Zor<C0B81> getOptionFactory() {
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final C915530Zp6 c915530Zp6 = this.d;
        return new InterfaceC915380Zor<C0B81>(context, c915530Zp6) { // from class: X.0Zp2
            public final Context LIZ;
            public final C0B83 LIZIZ;

            @Override // X.InterfaceC915380Zor
            public final List<C0B81> LIZ(List<Option> list) {
                if (list != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C0B80(this.LIZ, (Option) it.next(), this.LIZIZ) { // from class: X.0B81
                            public Map<Integer, View> d;

                            @Override // X.C0B80
                            public int getLayoutId() {
                                return R.layout.__res_0x7f0d3e31;
                            }

                            @Override // X.C0B80, X.InterfaceC915550Zp8
                            public final void LIZ() {
                                this.c = true;
                                LIZLLL(R.id.root_view).setBackgroundResource(R.drawable.__res_0x7f0861c5);
                                LIZLLL(R.id.kyg).setVisibility(0);
                            }

                            @Override // X.C0B80, X.InterfaceC915550Zp8
                            public final void LIZIZ() {
                                this.c = false;
                                LIZLLL(R.id.root_view).setBackgroundResource(R.drawable.__res_0x7f0861c6);
                                LIZLLL(R.id.kyg).setVisibility(8);
                            }

                            public final View LIZLLL(int i) {
                                if (this.d == null) {
                                    this.d = new LinkedHashMap();
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                    } else {
                                        return null;
                                    }
                                }
                                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            }

                            @Override // X.C0B80, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.opt1.SingleOption", "com_bytedance_android_livesdk_feedback_view_option_SingleOption_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, option, listener);
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(option, "option");
                                Intrinsics.checkNotNullParameter(listener, "listener");
                                this.d = new LinkedHashMap();
                                View.inflate(context, getLayoutId(), this);
                                TextView textView = (TextView) LIZLLL(R.id.sor);
                                String str = option.text;
                                textView.setText(str == null ? "" : str);
                            }
                        });
                    }
                    return arrayList;
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(c915530Zp6, "selectListener");
                this.LIZ = context;
                this.LIZIZ = c915530Zp6;
            }
        };
    }

    @Override // X.AbstractC915350Zoo, X.InterfaceC915410Zou
    public String getSelectResult() {
        String optionKey;
        StringBuilder sb = StringBuilderCache.get();
        String str = getQuestion().questionKey;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('-');
        InterfaceC915550Zp8 interfaceC915550Zp8 = this.c;
        if (interfaceC915550Zp8 != null && (optionKey = interfaceC915550Zp8.getOptionKey()) != null) {
            str2 = optionKey;
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final View LIZIZ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC915350Zoo, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.question.SingleOptionQuestion", "com_bytedance_android_livesdk_feedback_view_question_SingleOptionQuestion_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Zp6] */
    public C915460Zoz(Context context, Question question, final InterfaceC915560Zp9 listener) {
        super(context, question);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = new LinkedHashMap();
        this.d = new C0B83() { // from class: X.0Zp6
            @Override // X.C0B83
            public final void LIZIZ(C0B80 option) {
                Intrinsics.checkNotNullParameter(option, "option");
                if (Intrinsics.areEqual(this.LIZ.c, option)) {
                    C915460Zoz c915460Zoz = this.LIZ;
                    c915460Zoz.c = null;
                    listener.LIZ(c915460Zoz);
                }
            }

            @Override // X.C0B83
            public final void LIZ(InterfaceC915550Zp8 option) {
                Intrinsics.checkNotNullParameter(option, "option");
                if (!Intrinsics.areEqual(option, this.LIZ.c)) {
                    InterfaceC915550Zp8 interfaceC915550Zp8 = this.LIZ.c;
                    if (interfaceC915550Zp8 != null) {
                        interfaceC915550Zp8.LIZIZ();
                    }
                    C915460Zoz c915460Zoz = this.LIZ;
                    c915460Zoz.c = option;
                    listener.LIZIZ(c915460Zoz);
                }
            }
        };
        View.inflate(context, R.layout.__res_0x7f0d3e34, this);
        TextView textView = (TextView) LIZIZ(R.id.u_l_res_0x7f0a8bbc);
        if (textView != null) {
            textView.setText(question.questionText);
        }
        ViewGroup viewGroup = (ViewGroup) LIZIZ(R.id.sow);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            List<C0B81> listLIZ = LIZ();
            if (listLIZ != null) {
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    viewGroup.addView((View) it.next());
                }
            }
        }
    }
}
