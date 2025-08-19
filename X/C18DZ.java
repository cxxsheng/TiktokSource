package X;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18DZ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18DZ extends ViewModel {
    public static final /* synthetic */ int k = 0;
    public int b;
    public String c;
    public Bundle e;
    public Bundle f;
    public String g;
    public Bundle h;
    public Bundle i;
    public Bundle j;
    public int a = 1;
    public final MutableLiveData<String> d = new MutableLiveData<>();

    public final void Yk1(Intent intent) {
        if (intent != null && intent.getExtras() != null) {
            if (this.j == null) {
                this.j = new Bundle();
            }
            Bundle extras = intent.getExtras();
            Intrinsics.checkNotNull(extras);
            for (String str : extras.keySet()) {
                Bundle bundle = this.j;
                if (bundle != null) {
                    bundle.putString(str, String.valueOf(extras.get(str)));
                }
            }
        }
    }

    public final void Zk1(Intent intent) {
        Bundle bundle;
        if (intent != null && intent.getExtras() != null) {
            if (this.e == null) {
                this.e = new Bundle();
            }
            Bundle extras = intent.getExtras();
            Intrinsics.checkNotNull(extras);
            for (String str : extras.keySet()) {
                if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual(str, "channel") && (bundle = this.e) != null) {
                    bundle.putString(str, String.valueOf(extras.get(str)));
                }
            }
        }
    }
}
