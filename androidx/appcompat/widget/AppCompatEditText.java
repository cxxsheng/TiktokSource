package androidx.appcompat.widget;

import X.C0XNL;
import X.C14RO;
import X.C1CIK;
import X.C1CMQ;
import X.C1CMT;
import X.C1CMZ;
import X.C2233051CLk;
import X.C2233181CLx;
import X.C2233281CMh;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.OnReceiveContentViewBehavior;
import androidx.core.view.TintableBackgroundView;
import androidx.core.view.ViewCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes43.dex */
public class AppCompatEditText extends EditText implements TintableBackgroundView, OnReceiveContentViewBehavior {
    public final C2233051CLk mBackgroundTintHelper;
    public final C2233281CMh mDefaultOnReceiveContentListener;
    public final C1CMT mTextClassifierHelper;
    public final C1CMQ mTextHelper;

    public boolean androidx_appcompat_widget_AppCompatEditText__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return androidx_appcompat_widget_AppCompatEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // androidx.core.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            return c2233051CLk.LIZIZ();
        }
        return null;
    }

    @Override // androidx.core.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            return c2233051CLk.LIZJ();
        }
        return null;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        if (Build.VERSION.SDK_INT >= 28) {
            return super.getText();
        }
        return super.getEditableText();
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LIZ();
        }
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq != null) {
            c1cmq.LIZIZ();
        }
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C1CMT c1cmt;
        if (Build.VERSION.SDK_INT < 28 && (c1cmt = this.mTextClassifierHelper) != null) {
            TextClassifier textClassifier = c1cmt.LIZIZ;
            if (textClassifier == null) {
                TextClassificationManager textClassificationManager = (TextClassificationManager) c1cmt.LIZ.getContext().getSystemService(TextClassificationManager.class);
                if (textClassificationManager != null) {
                    return textClassificationManager.getTextClassifier();
                }
                return TextClassifier.NO_OP;
            }
            return textClassifier;
        }
        return super.getTextClassifier();
    }

    public AppCompatEditText(Context context) {
        this(context, null);
    }

    @Override // androidx.core.view.OnReceiveContentViewBehavior
    public ContentInfoCompat onReceiveContent(ContentInfoCompat contentInfoCompat) {
        return this.mDefaultOnReceiveContentListener.LIZ(this, contentInfoCompat);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.wrapCustomSelectionActionModeCallback(this, callback));
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJII(colorStateList);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJIIIIZZ(mode);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJ();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJFF(i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C1CMT c1cmt;
        if (Build.VERSION.SDK_INT < 28 && (c1cmt = this.mTextClassifierHelper) != null) {
            c1cmt.LIZIZ = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        final InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 && inputConnectionOnCreateInputConnection != null) {
            EditorInfoCompat.setInitialSurroundingText(editorInfo, getText());
        }
        C2233181CLx.LIZ(inputConnectionOnCreateInputConnection, editorInfo, this);
        String[] onReceiveContentMimeTypes = ViewCompat.getOnReceiveContentMimeTypes(this);
        if (inputConnectionOnCreateInputConnection != null && onReceiveContentMimeTypes != null) {
            EditorInfoCompat.setContentMimeTypes(editorInfo, onReceiveContentMimeTypes);
            final C1CMZ c1cmz = new C1CMZ(this);
            if (editorInfo != null) {
                if (i >= 25) {
                    return new InputConnectionWrapper(inputConnectionOnCreateInputConnection) { // from class: X.1CMb
                        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                        public final boolean commitContent(InputContentInfo inputContentInfo, int i2, Bundle bundle) {
                            C2233231CMc c2233231CMc;
                            InterfaceC2233271CMg interfaceC2233271CMg = c1cmz;
                            if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
                                c2233231CMc = new C2233231CMc(new C2233251CMe(inputContentInfo));
                            } else {
                                c2233231CMc = null;
                            }
                            if (((C1CMZ) interfaceC2233271CMg).LIZ(c2233231CMc, i2, bundle)) {
                                return true;
                            }
                            return super.commitContent(inputContentInfo, i2, bundle);
                        }
                    };
                }
                if (EditorInfoCompat.getContentMimeTypes(editorInfo).length != 0) {
                    return new InputConnectionWrapper(inputConnectionOnCreateInputConnection) { // from class: X.1CMa
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r8v0 */
                        /* JADX WARN: Type inference failed for: r8v3, types: [boolean] */
                        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                        public final boolean performPrivateCommand(String str, Bundle bundle) {
                            boolean z;
                            String str2;
                            String str3;
                            String str4;
                            String str5;
                            String str6;
                            String str7;
                            InterfaceC2233271CMg interfaceC2233271CMg = c1cmz;
                            int iLIZ = 0;
                            i = 0;
                            int i2 = 0;
                            if (bundle != null) {
                                if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                                    z = false;
                                } else if (TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                                    z = true;
                                }
                                if (z) {
                                    str2 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
                                } else {
                                    str2 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
                                }
                                ResultReceiver resultReceiver = (ResultReceiver) bundle.getParcelable(str2);
                                if (z) {
                                    str3 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
                                } else {
                                    str3 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
                                }
                                try {
                                    Uri uri = (Uri) bundle.getParcelable(str3);
                                    if (z) {
                                        str4 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
                                    } else {
                                        str4 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
                                    }
                                    ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(str4);
                                    if (z) {
                                        str5 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
                                    } else {
                                        str5 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
                                    }
                                    Uri uri2 = (Uri) bundle.getParcelable(str5);
                                    if (z) {
                                        str6 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
                                    } else {
                                        str6 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
                                    }
                                    int i3 = bundle.getInt(str6);
                                    if (z) {
                                        str7 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
                                    } else {
                                        str7 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
                                    }
                                    Bundle bundle2 = (Bundle) bundle.getParcelable(str7);
                                    if (uri != null && clipDescription != null) {
                                        iLIZ = ((C1CMZ) interfaceC2233271CMg).LIZ(new C2233231CMc(uri, clipDescription, uri2), i3, bundle2);
                                        i2 = iLIZ;
                                    }
                                    if (i2 != 0) {
                                        return true;
                                    }
                                } finally {
                                    if (resultReceiver != null) {
                                        resultReceiver.send(iLIZ, null);
                                    }
                                }
                            }
                            return super.performPrivateCommand(str, bundle);
                        }
                    };
                }
            } else {
                throw new NullPointerException("editorInfo must be non-null");
            }
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT >= 24 && dragEvent.getLocalState() == null && ViewCompat.getOnReceiveContentMimeTypes(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (activity != null && dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                        activity.requestDragAndDropPermissions(dragEvent);
                        int offsetForPosition = getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
                        beginBatchEdit();
                        try {
                            Selection.setSelection((Spannable) getText(), offsetForPosition);
                            ViewCompat.performReceiveContent(this, new ContentInfoCompat.Builder(dragEvent.getClipData(), 3).build());
                            return true;
                        } finally {
                            endBatchEdit();
                        }
                    }
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        ClipData clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip;
        int i2 = 0;
        if ((i == 16908322 || i == 16908337) && ViewCompat.getOnReceiveContentMimeTypes(this) != null) {
            ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null && (clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip = GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip(clipboardManager)) != null && clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip.getItemCount() > 0) {
                ContentInfoCompat.Builder builder = new ContentInfoCompat.Builder(clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip, 1);
                if (i != 16908322) {
                    i2 = 1;
                }
                builder.LIZ.setFlags(i2);
                ViewCompat.performReceiveContent(this, builder.build());
            }
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.__res_0x7f040466);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq != null) {
            c1cmq.LJ(i, context);
        }
    }

    public static boolean androidx_appcompat_widget_AppCompatEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppCompatEditText appCompatEditText, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appCompatEditText.androidx_appcompat_widget_AppCompatEditText__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appCompatEditText);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C14RO.LIZ(context);
        C1CIK.LIZ(getContext());
        C2233051CLk c2233051CLk = new C2233051CLk(this);
        this.mBackgroundTintHelper = c2233051CLk;
        c2233051CLk.LIZLLL(attributeSet, i);
        C1CMQ c1cmq = new C1CMQ(this);
        this.mTextHelper = c1cmq;
        this.mTextHelper.LIZLLL(attributeSet, i);
        c1cmq.LIZIZ();
        this.mTextClassifierHelper = new C1CMT(this);
        this.mDefaultOnReceiveContentListener = new C2233281CMh();
    }
}
