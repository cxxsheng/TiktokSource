package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feedback.Option;
import com.bytedance.android.live.base.model.feedback.Question;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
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
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915470Zp0 extends AbstractC915350Zoo<C287360B7z> {
    public Map<Integer, View> b;
    public final List<? extends InterfaceC915550Zp8> c;
    public InterfaceC915550Zp8 d;
    public final C915510Zp4 e;

    @Override // X.AbstractC915350Zoo, X.InterfaceC915410Zou
    public String getSelectToast() {
        InterfaceC915550Zp8 interfaceC915550Zp8 = this.d;
        if (interfaceC915550Zp8 != null) {
            return interfaceC915550Zp8.LIZJ();
        }
        return null;
    }

    @Override // X.AbstractC915350Zoo, X.InterfaceC915410Zou
    public Long getSubQuestionId() {
        InterfaceC915550Zp8 interfaceC915550Zp8 = this.d;
        if (interfaceC915550Zp8 != null) {
            return interfaceC915550Zp8.getSubQuestionId();
        }
        return null;
    }

    @Override // X.AbstractC915350Zoo
    public InterfaceC915380Zor<C287360B7z> getOptionFactory() {
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final C915510Zp4 c915510Zp4 = this.e;
        return new InterfaceC915380Zor<C287360B7z>(context, c915510Zp4) { // from class: X.0Zp1
            public final Context LIZ;
            public final C0B83 LIZIZ;

            @Override // X.InterfaceC915380Zor
            public final List<C287360B7z> LIZ(List<Option> list) {
                if (list != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C287360B7z(this.LIZ, (Option) it.next(), this.LIZIZ));
                    }
                    return arrayList;
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(c915510Zp4, "selectListener");
                this.LIZ = context;
                this.LIZIZ = c915510Zp4;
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
        InterfaceC915550Zp8 interfaceC915550Zp8 = this.d;
        if (interfaceC915550Zp8 != null && (optionKey = interfaceC915550Zp8.getOptionKey()) != null) {
            str2 = optionKey;
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC915410Zou
    public final void reset() {
        List<? extends InterfaceC915550Zp8> list = this.c;
        if (list != null && (!list.isEmpty())) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((InterfaceC915550Zp8) obj).LIZIZ();
                i = i2;
            }
        }
        this.d = null;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.question.GradeQuestion", "com_bytedance_android_livesdk_feedback_view_question_GradeQuestion_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Zp4] */
    public C915470Zp0(Context context, Question question, final InterfaceC915560Zp9 listener) {
        super(context, question);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = new LinkedHashMap();
        this.e = new C0B83() { // from class: X.0Zp4
            @Override // X.C0B83
            public final void LIZIZ(C0B80 option) {
                Intrinsics.checkNotNullParameter(option, "option");
            }

            @Override // X.C0B83
            public final void LIZ(InterfaceC915550Zp8 option) {
                Intrinsics.checkNotNullParameter(option, "option");
                List<? extends InterfaceC915550Zp8> list = this.LIZ.c;
                if (list != null) {
                    int iIndexOf = list.indexOf(option);
                    C915470Zp0 c915470Zp0 = this.LIZ;
                    c915470Zp0.d = option;
                    List<? extends InterfaceC915550Zp8> list2 = c915470Zp0.c;
                    if (list2 != null && (!list2.isEmpty())) {
                        int i = 0;
                        for (Object obj : list2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            InterfaceC915550Zp8 interfaceC915550Zp8 = (InterfaceC915550Zp8) obj;
                            if (i <= iIndexOf) {
                                interfaceC915550Zp8.LIZ();
                            } else {
                                interfaceC915550Zp8.LIZIZ();
                            }
                            i = i2;
                        }
                    }
                    listener.LIZIZ(this.LIZ);
                }
            }
        };
        View.inflate(context, R.layout.__res_0x7f0d3e2e, this);
        List<C287360B7z> listLIZ = LIZ();
        this.c = listLIZ;
        TextView textView = (TextView) LIZIZ(R.id.u_l_res_0x7f0a8bbc);
        if (textView != null) {
            textView.setText(question.questionText);
        }
        ViewGroup viewGroup = (ViewGroup) LIZIZ(R.id.sow);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            if (listLIZ != null) {
                int i = 0;
                for (Object obj : listLIZ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Object obj2 = (InterfaceC915550Zp8) obj;
                    if (i == 0) {
                        GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
                        layoutParams.width = UtilityKotlinExtentionsKt.LJIIJ(32);
                        layoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(32);
                        if ((obj2 instanceof View) && obj2 != null) {
                            viewGroup.addView((View) obj2, layoutParams);
                        }
                    } else {
                        GridLayout.LayoutParams layoutParams2 = new GridLayout.LayoutParams();
                        layoutParams2.width = UtilityKotlinExtentionsKt.LJIIJ(32);
                        layoutParams2.height = UtilityKotlinExtentionsKt.LJIIJ(32);
                        layoutParams2.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(24);
                        if ((obj2 instanceof View) && obj2 != null) {
                            viewGroup.addView((View) obj2, layoutParams2);
                        }
                    }
                    i = i2;
                }
            }
        }
    }
}
