package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;

/* renamed from: X.0aqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC954800aqR {
    void LIZ(int i);

    View LIZIZ(int i, boolean z);

    View LIZJ(ProfilePreInflateViewInfo profilePreInflateViewInfo, boolean z);

    boolean LIZLLL(int i);

    void addView(View view);

    <T extends View> T findViewById(int i);

    Context getContext();

    void removeAllViews();

    void removeView(View view);
}
