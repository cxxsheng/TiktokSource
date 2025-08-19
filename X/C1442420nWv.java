package X;

import Y.ACListenerS43S0100000_6;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.BroadcastSecurityApi;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.layout.WrapLineFlowLayout;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.IntroGuideButton;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.RoomIntroDataSource;
import com.bytedance.android.livesdk.widget.TextCorrectionEditText;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0nWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442420nWv {
    public static final /* synthetic */ int LJFF = 0;
    public final RoomIntroDataSource LIZ;
    public final TextCorrectionEditText LIZIZ;
    public final TextView LIZJ;
    public final ViewGroup LIZLLL;
    public String LJ;

    public final void LIZIZ() {
        Context context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        final TextCorrectionEditText textCorrectionEditText;
        String strLIZJ;
        String strLIZ = null;
        if (C1442510nX4.LIZ.getValue().booleanValue() && (textCorrectionEditText = this.LIZIZ) != null) {
            textCorrectionEditText.setListener(new InterfaceC1442760nXT() { // from class: X.0nWx
                @Override // X.InterfaceC1442760nXT
                public final void ignoreCorrection(String errorWord) {
                    Intrinsics.checkNotNullParameter(errorWord, "errorWord");
                    this.LIZ.getClass();
                    if (errorWord.length() != 0) {
                        ((BroadcastSecurityApi) LiveClient.get().getService(BroadcastSecurityApi.class)).ignoreCorrection(errorWord).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(308), MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(309), MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), new Action() { // from class: X.0nXB
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                            }
                        });
                    }
                }
            });
            textCorrectionEditText.setPopDown(false);
            textCorrectionEditText.setAdjustSize(true);
            C920310Zwo c920310Zwo = this.LIZ.LIZ;
            if (c920310Zwo != null) {
                strLIZJ = c920310Zwo.LIZJ();
            } else {
                strLIZJ = null;
            }
            textCorrectionEditText.setLiveType(strLIZJ);
            C920310Zwo c920310Zwo2 = this.LIZ.LIZ;
            if (c920310Zwo2 != null) {
                strLIZ = c920310Zwo2.LIZ();
            }
            textCorrectionEditText.setCurrentUserId(strLIZ);
            textCorrectionEditText.addTextChangedListener(new TextWatcher() { // from class: X.0nWy
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    Editable text;
                    if (textCorrectionEditText.getAutomaticChanged()) {
                        textCorrectionEditText.setAutomaticChanged(false);
                        return;
                    }
                    C1442420nWv c1442420nWv = this;
                    TextCorrectionEditText textCorrectionEditText2 = textCorrectionEditText;
                    c1442420nWv.getClass();
                    if (textCorrectionEditText2 != null && (text = textCorrectionEditText2.getText()) != null && text.length() != 0) {
                        ((BroadcastSecurityApi) LiveClient.get().getService(BroadcastSecurityApi.class)).textCorrection(textCorrectionEditText2.getText().toString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1442420nWv, 1134), MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(310), MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), new Action() { // from class: X.0nXC
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                            }
                        });
                    }
                }
            });
        }
        TextView textView = this.LIZJ;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        TextCorrectionEditText textCorrectionEditText2 = this.LIZIZ;
        if (textCorrectionEditText2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textCorrectionEditText2);
        }
        TextCorrectionEditText textCorrectionEditText3 = this.LIZIZ;
        if (textCorrectionEditText3 != null) {
            textCorrectionEditText3.addTextChangedListener(new TextWatcher() { // from class: X.0BNb
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    Editable editable;
                    int iLIZ = this.a.LIZ.LIZIZ().LIZ();
                    if (charSequence != null && charSequence.length() != 0 && charSequence.length() > iLIZ) {
                        if ((charSequence instanceof Editable) && (editable = (Editable) charSequence) != null) {
                            editable.delete(iLIZ, ((Editable) charSequence).length());
                        }
                        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a48c, Integer.valueOf(iLIZ)));
                    }
                }
            });
        }
        TextCorrectionEditText textCorrectionEditText4 = this.LIZIZ;
        if (textCorrectionEditText4 != null) {
            textCorrectionEditText4.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0nX6
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                    if (keyEvent != null && keyEvent.getKeyCode() == 66) {
                        return true;
                    }
                    return false;
                }
            });
        }
        String strLJ = this.LIZ.LIZIZ.LJ();
        if (strLJ != null && strLJ.length() != 0) {
            LIZJ(this.LIZ.LIZIZ.LJ(), false);
        }
        TextView textView2 = this.LIZJ;
        if (textView2 != null) {
            textView2.setText(this.LJ);
        }
        TextView textView3 = this.LIZJ;
        if (textView3 != null) {
            textView3.setHint(this.LIZ.LIZIZ().LJ());
        }
        TextCorrectionEditText textCorrectionEditText5 = this.LIZIZ;
        if (textCorrectionEditText5 != null) {
            textCorrectionEditText5.setHint(this.LIZ.LIZIZ().LJ());
        }
        TextView textView4 = this.LIZJ;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS43S0100000_6(this, 283));
        }
        List<IntroGuideButton> list = this.LIZ.LJ;
        if (list != null) {
            for (IntroGuideButton introGuideButton : list) {
                ViewGroup viewGroup = this.LIZLLL;
                if (viewGroup != null && (context = viewGroup.getContext()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c41, this.LIZLLL, false)) != null) {
                    TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kcl);
                    if (textView5 != null) {
                        textView5.setText(introGuideButton.getButtonText());
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, C05F3.LIZ(500L, new ALambdaS503S0200000_30(this, introGuideButton, 142)));
                    ViewGroup viewGroup2 = this.LIZLLL;
                    if (viewGroup2 != null) {
                        viewGroup2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                }
            }
        }
    }

    public final void LIZ(String text) {
        TextView textView;
        Editable text2;
        String string;
        Intrinsics.checkNotNullParameter(text, "text");
        String str = "";
        if (UIUtils.isViewVisible(this.LIZIZ)) {
            TextCorrectionEditText textCorrectionEditText = this.LIZIZ;
            if (textCorrectionEditText != null && (text2 = textCorrectionEditText.getText()) != null && (string = text2.toString()) != null) {
                str = string;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(text);
            String strRelease = StringBuilderCache.release(sb);
            TextCorrectionEditText textCorrectionEditText2 = this.LIZIZ;
            if (textCorrectionEditText2 != null) {
                textCorrectionEditText2.setText(strRelease);
            }
            TextCorrectionEditText textCorrectionEditText3 = this.LIZIZ;
            if (textCorrectionEditText3 != null) {
                textCorrectionEditText3.setSelection(RangesKt___RangesKt.coerceAtMost(strRelease.length(), this.LIZ.LIZIZ().LIZ()));
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        String str2 = this.LJ;
        if (str2 != null) {
            str = str2;
        }
        sb2.append(str);
        sb2.append(text);
        LIZJ(StringBuilderCache.release(sb2), true);
        String str3 = this.LJ;
        if (str3 == null || str3.length() == 0 || (textView = this.LIZJ) == null) {
            return;
        }
        textView.setText(this.LJ);
    }

    public final void LIZJ(String str, boolean z) {
        if (!z) {
            this.LJ = str;
            return;
        }
        int iLIZ = this.LIZ.LIZIZ().LIZ();
        if (str != null && str.length() > iLIZ) {
            String strSubstring = str.substring(0, iLIZ);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            this.LJ = strSubstring;
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a48c, Integer.valueOf(iLIZ)));
            return;
        }
        this.LJ = str;
    }

    public C1442420nWv(RoomIntroDataSource dataSource, TextCorrectionEditText textCorrectionEditText, TextView textView, WrapLineFlowLayout wrapLineFlowLayout) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LIZ = dataSource;
        this.LIZIZ = textCorrectionEditText;
        this.LIZJ = textView;
        this.LIZLLL = wrapLineFlowLayout;
    }
}
