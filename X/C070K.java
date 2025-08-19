package X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.070K, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C070K {
    void LIZ(Long l, long j, long j2, String str, String str2, long j3, String str3, String str4, DataCenter dataCenter, Context context);

    boolean LIZIZ(Episode episode, Context context, String str, boolean z, C070G c070g, IBaseUser iBaseUser, DataCenter dataCenter);

    void logReport(boolean z, String str, String str2, String str3, String str4, ViewModel viewModel, String str5);
}
