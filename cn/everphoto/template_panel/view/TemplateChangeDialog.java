package cn.everphoto.template_panel.view;

import X.C06SY;
import X.C1147970fs0;
import Y.ACListenerS41S0100000_3;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.CircularProgressView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TemplateChangeDialog extends AlertDialog {
    public static final C1147970fs0 Companion = new Object() { // from class: X.0fs0
    };
    public ValueAnimator mAnimator;
    public View mCancelView;
    public boolean mCreated;
    public boolean mIndeterminate;
    public CircularProgressView mLoadingProgressView;
    public int mMaxProgress;
    public CharSequence mMessage;
    public TextView mMessageView;
    public int mProgressIntValue;
    public TextView mProgressTextView;
    public View mRootView;
    public C06SY onCancelViewListener;

    private final void resetAnimator() {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.mAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        this.mAnimator = null;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        setProgress(0);
        CircularProgressView circularProgressView = this.mLoadingProgressView;
        CircularProgressView circularProgressView2 = null;
        if (circularProgressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingProgressView");
            circularProgressView = null;
        }
        circularProgressView.setVisibility(0);
        CircularProgressView circularProgressView3 = this.mLoadingProgressView;
        if (circularProgressView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingProgressView");
        } else {
            circularProgressView2 = circularProgressView3;
        }
        circularProgressView2.LIZJ();
        resetAnimator();
        super.dismiss();
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mRootView = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.nhr);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mMessageView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.kf__res_0x7f0a4712);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mLoadingProgressView = (CircularProgressView) viewFindViewById3;
        this.mCancelView = findViewById(R.id.c1q);
        View viewFindViewById4 = findViewById(R.id.progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mProgressTextView = (TextView) viewFindViewById4;
        View view = this.mCancelView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 3));
        }
        CircularProgressView circularProgressView = this.mLoadingProgressView;
        View view2 = null;
        if (circularProgressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingProgressView");
            circularProgressView = null;
        }
        circularProgressView.setVisibility(4);
        View view3 = this.mRootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view2 = view3;
        }
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061c1b));
    }

    public final void setOnCancelViewListener(C06SY onCancelViewListener) {
        Intrinsics.checkNotNullParameter(onCancelViewListener, "onCancelViewListener");
        this.onCancelViewListener = onCancelViewListener;
    }

    public final void showOrHideCancelView(boolean z) {
        int i;
        View view = this.mCancelView;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    private final void setMax(int i) {
        if (this.mCreated) {
            CircularProgressView circularProgressView = this.mLoadingProgressView;
            if (circularProgressView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingProgressView");
                circularProgressView = null;
            }
            circularProgressView.setMaxProgress(i);
        }
        this.mMaxProgress = i;
    }

    private final void setIndeterminate(boolean z) {
        int i;
        if (this.mCreated) {
            CircularProgressView circularProgressView = this.mLoadingProgressView;
            TextView textView = null;
            if (circularProgressView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingProgressView");
                circularProgressView = null;
            }
            circularProgressView.setIndeterminate(z);
            TextView textView2 = this.mProgressTextView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProgressTextView");
            } else {
                textView = textView2;
            }
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            textView.setVisibility(i);
        }
        this.mIndeterminate = z;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1f01);
        initView();
        this.mCreated = true;
        setMessage(this.mMessage);
        setIndeterminate(this.mIndeterminate);
        setMax(this.mMaxProgress);
        setProgress(this.mProgressIntValue);
        setCanceledOnTouchOutside(false);
    }

    @Override // android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        int i;
        if (this.mCreated) {
            TextView textView = this.mMessageView;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMessageView");
                textView = null;
            }
            textView.setText(charSequence);
            TextView textView3 = this.mMessageView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMessageView");
            } else {
                textView2 = textView3;
            }
            if (TextUtils.isEmpty(charSequence)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
        }
        this.mMessage = charSequence;
    }

    public final void setProgressWithAnimator(final int i) {
        final int i2 = this.mProgressIntValue;
        if (i <= i2) {
            return;
        }
        resetAnimator();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        this.mAnimator = duration;
        if (duration != null) {
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0frz
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.a.setProgress(i2 + ((int) ((i - r2) * it.getAnimatedFraction())));
                }
            });
        }
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    public final void setProgress(int i) {
        if (this.mCreated) {
            TextView textView = this.mProgressTextView;
            CircularProgressView circularProgressView = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProgressTextView");
                textView = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
            CircularProgressView circularProgressView2 = this.mLoadingProgressView;
            if (circularProgressView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingProgressView");
                circularProgressView2 = null;
            }
            circularProgressView2.setProgress(i);
            if (i > 0) {
                CircularProgressView circularProgressView3 = this.mLoadingProgressView;
                if (circularProgressView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadingProgressView");
                    circularProgressView3 = null;
                }
                if (circularProgressView3.getVisibility() == 4) {
                    CircularProgressView circularProgressView4 = this.mLoadingProgressView;
                    if (circularProgressView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLoadingProgressView");
                    } else {
                        circularProgressView = circularProgressView4;
                    }
                    circularProgressView.setVisibility(0);
                }
            }
        }
        this.mProgressIntValue = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateChangeDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mMaxProgress = 100;
    }
}
