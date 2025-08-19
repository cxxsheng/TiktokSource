package X;

import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.118y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194953118y implements ActivityStack.OnAppBackGroundListener {
    public static final C194953118y a = new C194953118y();
    public static boolean b = true;

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        b = false;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }
}
