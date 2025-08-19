package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.LineHeightSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.toast.ToastDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.visual_speech.config.VisualSpeechConfig;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.action.VisualSpeechSentenceForwardAction$startSentenceForward$1;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0LAX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LAX {
    public final Context LIZ;
    public final TransmitHandler LIZIZ;
    public final AtomicBoolean LIZJ;
    public PopupToast LIZLLL;
    public final C0LAW LJ;
    public final Lazy LJFF;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0LAW] */
    public C0LAX(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VisualSpeechSentenceForwardAction_<init>_mainHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new AtomicBoolean(false);
        this.LJ = new Runnable() { // from class: X.0LAW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ToastDialog toastDialog;
                ToastDialog toastDialog2;
                Window window;
                final C0LAX c0lax = this.a;
                c0lax.LIZLLL = DuxToast.showDoubleBallLoadingToast(c0lax.LIZ, "加载中", new DuxToast.onLoadingCancelListener() { // from class: X.0LAV
                    @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                    public final void LIZ(PopupToast popupToast) {
                        c0lax.LIZJ.set(true);
                        c0lax.getClass();
                        C0LAX.LIZ(popupToast);
                        c0lax.LIZLLL = null;
                    }
                });
                PopupToast popupToast = this.a.LIZLLL;
                if (popupToast != null && (toastDialog2 = popupToast.LIZLLL) != null && (window = toastDialog2.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 32);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 16);
                }
                PopupToast popupToast2 = this.a.LIZLLL;
                if (popupToast2 != null && (toastDialog = popupToast2.LIZLLL) != null) {
                    toastDialog.setCancelable(false);
                }
            }
        };
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(306));
    }

    public static void LIZ(PopupToast popupToast) {
        if (popupToast == null || popupToast.LJIIIZ) {
            return;
        }
        try {
            if (popupToast.LIZLLL.isShowing()) {
                popupToast.LIZLLL.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.q.act1.vis7", "dispoptoa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(C21592119Vk segment, C19VI params) {
        String absolutePath;
        FragmentActivity fragmentActivity;
        String nickname;
        User author;
        String string;
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(params, "params");
        Context context = this.LIZ;
        Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d09ee, (ViewGroup) null);
        if (viewInflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 260, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 465, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
            String str = "";
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath()) == null) {
                absolutePath = "";
            }
            C1540640q5L c1540640q5L = new C1540640q5L(context, new File(absolutePath, "offlineX"), C1532150pre.LJ.LIZ());
            try {
                try {
                    String strLIZIZ = c1540640q5L.LIZIZ("douyin_aitext_resource/aitext_repost_font.ttf");
                    if (strLIZIZ != null) {
                        typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(strLIZIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.q.act1.vis7", "gsen7for6typ", "java/lang/Exception", ProfileManager.VERSION);
                }
                c1540640q5L.LIZJ();
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jic);
                if (textView != null) {
                    textView.setText((String) VisualSpeechConfig.LJIILL.getValue());
                    if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null) {
                        textView.setTypeface(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile);
                    }
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jh_);
                if (textView2 != null) {
                    CharSequence charSequence = segment.LIZJ;
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        if (i < charSequence.length()) {
                            int i3 = i2 + 1;
                            if (charSequence.charAt(i) != '\n') {
                                break;
                            }
                            i++;
                            i2 = i3;
                        } else {
                            i2 = 0;
                            break;
                        }
                    }
                    CharSequence charSequenceSubSequence = charSequence.subSequence(i2, charSequence.length());
                    segment.LIZJ = charSequenceSubSequence;
                    segment.LIZIZ += i2;
                    if (charSequenceSubSequence != null && (string = charSequenceSubSequence.toString()) != null) {
                        str = string;
                    }
                    int i4 = segment.LIZIZ;
                    int i5 = segment.LIZ;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    spannableStringBuilder.setSpan(new LineHeightSpan(iRoundToInt) { // from class: X.0Wnl
                        public final int a;

                        {
                            this.a = iRoundToInt;
                        }

                        @Override // android.text.style.LineHeightSpan
                        public final void chooseHeight(CharSequence charSequence2, int i6, int i7, int i8, int i9, Paint.FontMetricsInt fontMetricsInt) {
                            if (fontMetricsInt == null) {
                                return;
                            }
                            fontMetricsInt.descent = this.a + fontMetricsInt.ascent;
                        }
                    }, 0, str.length(), 34);
                    Set<Integer> set = params.j;
                    if (set != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : set) {
                            int iIntValue = ((Number) obj).intValue();
                            if (i4 <= iIntValue && iIntValue <= i5) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            int iIntValue2 = ((Number) it.next()).intValue() - i4;
                            int i6 = iIntValue2 + 1;
                            int i7 = iIntValue2 + 2;
                            if (i7 <= str.length()) {
                                spannableStringBuilder.setSpan(new C19VD(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), i6, i7, 34);
                            }
                        }
                    }
                    textView2.setText(spannableStringBuilder);
                    if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null) {
                        textView2.setTypeface(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile);
                    }
                }
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jh__res_0x7f0a411b);
                if (textView3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('@');
                    Aweme aweme = params.getAweme();
                    if (aweme != null && (author = aweme.getAuthor()) != null) {
                        nickname = author.getNickname();
                    } else {
                        nickname = null;
                    }
                    sb.append(nickname);
                    textView3.setText(StringBuilderCache.release(sb));
                    if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null) {
                        textView3.setTypeface(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile);
                    }
                }
                viewInflate.measure(View.MeasureSpec.makeMeasureSpec(viewInflate.getLayoutParams().width, 1073741824), View.MeasureSpec.makeMeasureSpec(viewInflate.getLayoutParams().height, 1073741824));
                viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewInflate.getWidth(), viewInflate.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                viewInflate.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                Context context2 = this.LIZ;
                if (!(context2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context2) == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new VisualSpeechSentenceForwardAction$startSentenceForward$1(this, fragmentActivity, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, viewInflate, context2, params, segment, null), 3, null);
            } catch (Throwable th) {
                c1540640q5L.LIZJ();
                throw th;
            }
        }
    }
}
