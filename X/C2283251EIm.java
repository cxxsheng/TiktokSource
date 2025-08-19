package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1EIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2283251EIm extends LayoutInflater {
    public static final String[] LIZ = {"android.widget.", "android.webkit.", "android.app."};

    public C2283251EIm(Context context) {
        super(context);
    }

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context context) {
        return new C2283251EIm(context);
    }

    @Override // android.view.LayoutInflater
    public final View onCreateView(String str, AttributeSet attributeSet) throws InflateException, ClassNotFoundException {
        View viewCreateView;
        for (String str2 : LIZ) {
            try {
                viewCreateView = createView(str, str2, attributeSet);
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.lay.liv368", "ocv", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            }
            if (viewCreateView != null) {
                return viewCreateView;
            }
        }
        return super.onCreateView(str, attributeSet);
    }
}
