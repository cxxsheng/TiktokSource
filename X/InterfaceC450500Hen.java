package X;

import android.content.Context;
import com.bytedance.android.service.manager.pull.PullConfiguration;
import com.bytedance.push.pull.PullScene;

/* renamed from: X.0Hen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC450500Hen {
    PullConfiguration LIZ();

    long LIZIZ();

    void LIZJ();

    void LIZLLL(Context context, int i, PullScene pullScene);

    void initOnApplication();

    void requestAndShowContent(String str);

    void start(PullConfiguration pullConfiguration);
}
