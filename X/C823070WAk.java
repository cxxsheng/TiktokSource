package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.webkit.WebSettings;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;

/* renamed from: X.0WAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823070WAk extends C823080WAl {
    public static boolean a;

    @Override // X.C823080WAl, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->create input connection, is edit: ");
        sb.append(false);
        C0IFT.LJFF("openSDK_LOG.SecureWebView", StringBuilderCache.release(sb));
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("-->onCreateInputConnection, inputConn is ");
        sb2.append(inputConnectionOnCreateInputConnection);
        C0IFT.LJII("openSDK_LOG.SecureWebView", StringBuilderCache.release(sb2));
        if (inputConnectionOnCreateInputConnection != null) {
            a = true;
            final InputConnection inputConnectionOnCreateInputConnection2 = super.onCreateInputConnection(editorInfo);
            return new InputConnectionWrapper(inputConnectionOnCreateInputConnection2) { // from class: X.0WAo
                public static String LIZ;

                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public final boolean sendKeyEvent(KeyEvent keyEvent) {
                    if (keyEvent.getAction() == 0) {
                        C0IFT.LJFF("openSDK_LOG.CaptureInputConnection", "sendKeyEvent");
                        LIZ = String.valueOf((char) keyEvent.getUnicodeChar());
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("s: ");
                        sb3.append(LIZ);
                        C0IFT.LIZIZ("openSDK_LOG.CaptureInputConnection", StringBuilderCache.release(sb3));
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("-->sendKeyEvent: ");
                    sb4.append(LIZ);
                    C0IFT.LIZIZ("openSDK_LOG.CaptureInputConnection", StringBuilderCache.release(sb4));
                    return super.sendKeyEvent(keyEvent);
                }

                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public final boolean commitText(CharSequence charSequence, int i) {
                    LIZ = charSequence.toString();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("-->commitText: ");
                    sb3.append(charSequence.toString());
                    C0IFT.LJII("openSDK_LOG.CaptureInputConnection", StringBuilderCache.release(sb3));
                    return super.commitText(charSequence, i);
                }

                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public final boolean setComposingText(CharSequence charSequence, int i) {
                    LIZ = charSequence.toString();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("-->setComposingText: ");
                    sb3.append(charSequence.toString());
                    C0IFT.LJII("openSDK_LOG.CaptureInputConnection", StringBuilderCache.release(sb3));
                    return super.setComposingText(charSequence, i);
                }
            };
        }
        a = false;
        return inputConnectionOnCreateInputConnection;
    }

    @Override // X.C823080WAl, android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C823070WAk(Context context) {
        super(context);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && WebViewCSRFSettings.INSTANCE.get()) {
            WebSettings settings = getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, sb.toString());
            }
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->dispatchKeyEvent, is device support: ");
        sb.append(a);
        C0IFT.LIZIZ("openSDK_LOG.SecureWebView", StringBuilderCache.release(sb));
        if (!a) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 4) {
                if (keyCode != 66) {
                    if (keyCode != 67) {
                        if (keyEvent.getUnicodeChar() == 0) {
                            return super.dispatchKeyEvent(keyEvent);
                        }
                        return super.dispatchKeyEvent(keyEvent);
                    }
                    return super.dispatchKeyEvent(keyEvent);
                }
                return super.dispatchKeyEvent(keyEvent);
            }
            return super.dispatchKeyEvent(keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->onKeyDown, is device support: ");
        sb.append(a);
        C0IFT.LIZIZ("openSDK_LOG.SecureWebView", StringBuilderCache.release(sb));
        if (!a) {
            return super.onKeyDown(i, keyEvent);
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 4) {
                if (keyCode != 66) {
                    if (keyCode != 67) {
                        if (keyEvent.getUnicodeChar() == 0) {
                            return super.onKeyDown(i, keyEvent);
                        }
                        return super.onKeyDown(i, keyEvent);
                    }
                    return super.onKeyDown(i, keyEvent);
                }
                return super.onKeyDown(i, keyEvent);
            }
            return super.onKeyDown(i, keyEvent);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
