package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.ReplayMessageTracer;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.PanelType;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.VSInputPanelLayout;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.view.StablePrefixGradientEditText;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.07Q1, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07Q1 extends AbstractC1901107Py {
    public StablePrefixGradientEditText l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f1253m;
    public final C07Q4 n;
    public final C07Q2 o;
    public final C07Q6 p;

    @Override // X.AbstractC1901107Py
    public final List<String> LJIIL() {
        return CollectionsKt__CollectionsKt.mutableListOf("emojiSelect", "emojiDelete");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.07Q4] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.07Q2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.07Q6] */
    public C07Q1() {
        C1621630sBy.LJ(R.color.__res_0x7f062382);
        this.f1253m = ReplayConfigSettingKeys.REPLAY_COMMENT_WORDS_COUNT_LIMIT.getValue();
        this.n = new TextWatcher() { // from class: X.07Q4
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                int trimmedLength = TextUtils.getTrimmedLength(string);
                Integer num = this.a.f1253m;
                Intrinsics.checkNotNullExpressionValue(num, "access$getMaxInputLength$p(...)");
                C1584790rEY c1584790rEYLIZ = C1584760rEV.LIZ(num.intValue(), editable, true);
                if (c1584790rEYLIZ != null) {
                    trimmedLength = c1584790rEYLIZ.LIZIZ;
                }
                this.a.getClass();
                DataCenter dataCenter = this.a.b;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("vsDanmuInputLength", Integer.valueOf(trimmedLength));
                }
                C07Q1 c07q1 = this.a;
                DataCenter dataCenter2 = c07q1.b;
                if (dataCenter2 != null) {
                    StablePrefixGradientEditText stablePrefixGradientEditText = c07q1.l;
                    if (stablePrefixGradientEditText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                        stablePrefixGradientEditText = null;
                    }
                    String prefixStr = stablePrefixGradientEditText.getPrefixStr();
                    Intrinsics.checkNotNullExpressionValue(prefixStr, "getPrefixStr(...)");
                    dataCenter2.lambda$put$1("danmuInput", StringsKt__StringsJVMKt.replaceFirst$default(string, prefixStr, "", false, 4, (Object) null));
                }
            }
        };
        this.o = new C07QP() { // from class: X.07Q2
            @Override // X.C07QP
            public final void LIZJ(PanelType previousPanelType, PanelType currentPanelType) {
                BehaviorSubject<Boolean> behaviorSubject;
                Intrinsics.checkNotNullParameter(previousPanelType, "previousPanelType");
                Intrinsics.checkNotNullParameter(currentPanelType, "currentPanelType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("switch danmaku input panel: ");
                sb.append(previousPanelType);
                sb.append(" to ");
                sb.append(currentPanelType);
                ReplayMessageTracer.LIZIZ(StringBuilderCache.release(sb));
                int i = C07QA.LIZ[currentPanelType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        InterfaceC1818206xV interfaceC1818206xVLIZLLL = C1704906fE.LIZLLL();
                        if (interfaceC1818206xVLIZLLL != null) {
                            interfaceC1818206xVLIZLLL.e1(true);
                            return;
                        }
                        return;
                    }
                    InterfaceC1818206xV interfaceC1818206xVLIZLLL2 = C1704906fE.LIZLLL();
                    if (interfaceC1818206xVLIZLLL2 == null) {
                        return;
                    }
                    interfaceC1818206xVLIZLLL2.e1(true);
                    return;
                }
                Context contextLJIIIZ = this.a.LJIIIZ();
                StablePrefixGradientEditText stablePrefixGradientEditText = this.a.l;
                if (stablePrefixGradientEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                    stablePrefixGradientEditText = null;
                }
                C1303204wd.LIZ(contextLJIIIZ, stablePrefixGradientEditText);
                C07QD c07qd = this.a.j;
                if (c07qd != null && (behaviorSubject = c07qd.LIZ) != null) {
                    behaviorSubject.onNext(Boolean.TRUE);
                }
                InterfaceC1818206xV interfaceC1818206xVLIZLLL3 = C1704906fE.LIZLLL();
                if (interfaceC1818206xVLIZLLL3 == null) {
                    return;
                }
                interfaceC1818206xVLIZLLL3.e1(false);
            }
        };
        this.p = new TextView.OnEditorActionListener() { // from class: X.07Q6
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                BehaviorSubject<Boolean> behaviorSubject;
                if (i != 4) {
                    return false;
                }
                StablePrefixGradientEditText stablePrefixGradientEditText = this.a.l;
                if (stablePrefixGradientEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                    stablePrefixGradientEditText = null;
                }
                Editable text = stablePrefixGradientEditText.getText();
                if (text == null || StringsKt__StringsKt.isBlank(text)) {
                    return false;
                }
                C07QD c07qd = this.a.j;
                if (c07qd != null && (behaviorSubject = c07qd.LIZIZ) != null) {
                    behaviorSubject.onNext(Boolean.TRUE);
                }
                return true;
            }
        };
    }

    @Override // X.AbstractC1901107Py, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // X.AbstractC1901107Py
    /* renamed from: LJIILJJIL */
    public final void onChanged(KVData kVData) {
        C07QO c07qo;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            StablePrefixGradientEditText stablePrefixGradientEditText = null;
            if (iHashCode != 983704977) {
                if (iHashCode == 1413141730 && key.equals("emojiSelect") && (c07qo = (C07QO) kVData.getData()) != null && !TextUtils.isEmpty(c07qo.getDescription())) {
                    StablePrefixGradientEditText stablePrefixGradientEditText2 = this.l;
                    if (stablePrefixGradientEditText2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                        stablePrefixGradientEditText2 = null;
                    }
                    int selectionStart = stablePrefixGradientEditText2.getSelectionStart();
                    StablePrefixGradientEditText stablePrefixGradientEditText3 = this.l;
                    if (stablePrefixGradientEditText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                    } else {
                        stablePrefixGradientEditText = stablePrefixGradientEditText3;
                    }
                    Editable text = stablePrefixGradientEditText.getText();
                    if (text != null) {
                        text.insert(selectionStart, AnonymousClass0701.LJ().LIZIZ(c07qo.getDescription(), this.k));
                        return;
                    }
                    return;
                }
                return;
            }
            if (!key.equals("emojiDelete")) {
                return;
            }
            KeyEvent keyEvent = new KeyEvent(0, 67);
            StablePrefixGradientEditText stablePrefixGradientEditText4 = this.l;
            if (stablePrefixGradientEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            } else {
                stablePrefixGradientEditText = stablePrefixGradientEditText4;
            }
            stablePrefixGradientEditText.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // X.AbstractC1901107Py
    public final void LJI(C07QK t2) {
        Integer num;
        BehaviorSubject<Boolean> behaviorSubject;
        InterfaceC918970Zue interfaceC918970Zue;
        BehaviorSubject<PanelType> behaviorSubject2;
        InterfaceC918970Zue interfaceC918970Zue2;
        BehaviorSubject<Boolean> behaviorSubject3;
        InterfaceC918970Zue interfaceC918970Zue3;
        String str;
        String str2;
        int length;
        Integer num2;
        Intrinsics.checkNotNullParameter(t2, "t");
        super.LJI(t2);
        DataCenter dataCenter = this.b;
        StablePrefixGradientEditText stablePrefixGradientEditText = null;
        if (dataCenter != null) {
            num = (Integer) dataCenter.get("VSDanmuInputMaxInputLength");
        } else {
            num = null;
        }
        this.f1253m = num;
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null && (num2 = (Integer) dataCenter2.get("VSDanmuInputTextColor")) != null) {
            num2.intValue();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIIIZZ(), R.id.foc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (StablePrefixGradientEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Rect rect = new Rect();
        rect.top -= (int) UIUtils.dip2Px(LJIIIZ(), 10.0f);
        rect.bottom -= (int) UIUtils.dip2Px(LJIIIZ(), 10.0f);
        StablePrefixGradientEditText stablePrefixGradientEditText2 = this.l;
        if (stablePrefixGradientEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            stablePrefixGradientEditText2 = null;
        }
        StablePrefixGradientEditText stablePrefixGradientEditText3 = this.l;
        if (stablePrefixGradientEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            stablePrefixGradientEditText3 = null;
        }
        stablePrefixGradientEditText2.setTouchDelegate(new TouchDelegate(rect, stablePrefixGradientEditText3));
        StablePrefixGradientEditText stablePrefixGradientEditText4 = this.l;
        if (stablePrefixGradientEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            stablePrefixGradientEditText4 = null;
        }
        stablePrefixGradientEditText4.setTextEmojiSize(this.k);
        StablePrefixGradientEditText stablePrefixGradientEditText5 = this.l;
        if (stablePrefixGradientEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            stablePrefixGradientEditText5 = null;
        }
        stablePrefixGradientEditText5.addTextChangedListener(this.n);
        DataCenter dataCenter3 = this.b;
        if (dataCenter3 != null && (str2 = (String) dataCenter3.get("VSInputInitText")) != null) {
            StablePrefixGradientEditText stablePrefixGradientEditText6 = this.l;
            if (stablePrefixGradientEditText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                stablePrefixGradientEditText6 = null;
            }
            stablePrefixGradientEditText6.setText(str2);
            StablePrefixGradientEditText stablePrefixGradientEditText7 = this.l;
            if (stablePrefixGradientEditText7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                stablePrefixGradientEditText7 = null;
            }
            StablePrefixGradientEditText stablePrefixGradientEditText8 = this.l;
            if (stablePrefixGradientEditText8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                stablePrefixGradientEditText8 = null;
            }
            Editable text = stablePrefixGradientEditText8.getText();
            if (text != null) {
                length = text.length();
            } else {
                length = 0;
            }
            stablePrefixGradientEditText7.setSelection(length);
        }
        DataCenter dataCenter4 = this.b;
        if (dataCenter4 != null && (str = (String) dataCenter4.get("VSDanmuInputPanelHintText")) != null) {
            StablePrefixGradientEditText stablePrefixGradientEditText9 = this.l;
            if (stablePrefixGradientEditText9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                stablePrefixGradientEditText9 = null;
            }
            stablePrefixGradientEditText9.setHint(str);
        }
        StablePrefixGradientEditText stablePrefixGradientEditText10 = this.l;
        if (stablePrefixGradientEditText10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
        } else {
            stablePrefixGradientEditText = stablePrefixGradientEditText10;
        }
        stablePrefixGradientEditText.setOnEditorActionListener(this.p);
        C07QD c07qd = this.j;
        if (c07qd != null && (behaviorSubject3 = c07qd.LIZ) != null && (interfaceC918970Zue3 = (InterfaceC918970Zue) behaviorSubject3.as(LJ())) != null) {
            interfaceC918970Zue3.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 310), 170));
        }
        C07QD c07qd2 = this.j;
        if (c07qd2 != null && (behaviorSubject2 = c07qd2.LIZJ) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) behaviorSubject2.as(LJ())) != null) {
            interfaceC918970Zue2.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 311), 170));
        }
        C07QD c07qd3 = this.j;
        if (c07qd3 != null && (behaviorSubject = c07qd3.LIZLLL) != null && (interfaceC918970Zue = (InterfaceC918970Zue) behaviorSubject.as(LJ())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 312), 170));
        }
        VSInputPanelLayout vSInputPanelLayoutLJII = LJII();
        C07Q2 onPanelSwitchListener = this.o;
        vSInputPanelLayoutLJII.getClass();
        Intrinsics.checkNotNullParameter(onPanelSwitchListener, "onPanelSwitchListener");
        vSInputPanelLayoutLJII.e.add(onPanelSwitchListener);
    }
}
