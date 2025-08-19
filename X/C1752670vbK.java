package X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752670vbK implements AmeSSActivity.IOnActivityResultListener {
    public final String a;
    public WeakReference<Fragment> b;

    public C1752670vbK(Fragment fragment, String tag) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.a = tag;
        this.b = new WeakReference<>(fragment);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(" init");
        IMLog.i(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
    public final void onActivityResult(int i, int i2, Intent intent) {
        Fragment fragment;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" ImShootActivityResultExp onActivityResult innerFragment ");
        sb.append(this.b);
        IMLog.i(StringBuilderCache.release(sb));
        WeakReference<Fragment> weakReference = this.b;
        if (weakReference != null && (fragment = weakReference.get()) != null) {
            fragment.onActivityResult(i, i2, intent);
        }
    }
}
