package cn.everphohto.template_base.widget;

import X.InterfaceC2148708Ne;
import Y.ACListenerS42S0100000_4;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.CircularProgressView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DmtCancelableProgressDialog extends AlertDialog {
    public View mCancelView;
    public boolean mCreated;
    public boolean mIndeterminate;
    public CircularProgressView mLodingProgressView;
    public int mMaxProgress;
    public CharSequence mMessage;
    public TextView mMessageView;
    public int mProgressIntValue;
    public TextView mProgressTextView;
    public View mRootView;
    public InterfaceC2148708Ne onCancelViewListener;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        CircularProgressView circularProgressView = this.mLodingProgressView;
        if (circularProgressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLodingProgressView");
            circularProgressView = null;
        }
        circularProgressView.LIZJ();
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
        this.mLodingProgressView = (CircularProgressView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.c1q);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mCancelView = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.mProgressTextView = (TextView) viewFindViewById5;
        View view = this.mCancelView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCancelView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 11));
    }

    public final void setOnCancelViewListener(InterfaceC2148708Ne onCancelViewListener) {
        Intrinsics.checkNotNullParameter(onCancelViewListener, "onCancelViewListener");
        this.onCancelViewListener = onCancelViewListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DmtCancelableProgressDialog(Context context) {
        super(context, 3);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mMaxProgress = 100;
    }

    private final void setMax(int i) {
        if (this.mCreated) {
            CircularProgressView circularProgressView = this.mLodingProgressView;
            if (circularProgressView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLodingProgressView");
                circularProgressView = null;
            }
            circularProgressView.setMaxProgress(i);
        }
        this.mMaxProgress = i;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d211b);
        initView();
        this.mCreated = true;
        setMessage(this.mMessage);
        setIndeterminate(this.mIndeterminate);
        setMax(this.mMaxProgress);
        setProgress(this.mProgressIntValue);
        setCanceledOnTouchOutside(false);
    }

    public final void setBackground(Drawable drawable) {
        if (this.mCreated) {
            View view = this.mRootView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view = null;
            }
            Drawable drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f080a59);
            Intrinsics.checkNotNull(drawable2);
            view.setBackground(new LayerDrawable(new Drawable[]{drawable, drawable2}));
        }
    }

    public final void setIndeterminate(boolean z) {
        int i;
        if (this.mCreated) {
            CircularProgressView circularProgressView = this.mLodingProgressView;
            TextView textView = null;
            if (circularProgressView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLodingProgressView");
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
            CircularProgressView circularProgressView2 = this.mLodingProgressView;
            if (circularProgressView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLodingProgressView");
                circularProgressView2 = null;
            }
            circularProgressView2.setProgress(i);
            if (i > 0) {
                CircularProgressView circularProgressView3 = this.mLodingProgressView;
                if (circularProgressView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLodingProgressView");
                    circularProgressView3 = null;
                }
                if (circularProgressView3.getVisibility() == 8) {
                    CircularProgressView circularProgressView4 = this.mLodingProgressView;
                    if (circularProgressView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLodingProgressView");
                    } else {
                        circularProgressView = circularProgressView4;
                    }
                    circularProgressView.setVisibility(0);
                }
            }
        }
        this.mProgressIntValue = i;
    }
}
