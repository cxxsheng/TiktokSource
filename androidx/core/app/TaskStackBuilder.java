package androidx.core.app;

import X.C0H7H;
import X.C459750Hti;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class TaskStackBuilder implements Iterable<Intent> {
    public final ArrayList<Intent> a = new ArrayList<>();
    public final Context b;

    public interface SupportParentable {
        Intent getSupportParentActivityIntent();
    }

    public int getIntentCount() {
        return this.a.size();
    }

    @Override // java.lang.Iterable
    public final Iterator<Intent> iterator() {
        return this.a.iterator();
    }

    public void startActivities() {
        if (!this.a.isEmpty()) {
            Intent[] intentArr = (Intent[]) this.a.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (!ContextCompat.startActivities(this.b, intentArr, null)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.b, intent);
                return;
            }
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    public static TaskStackBuilder create(Context context) {
        return new TaskStackBuilder(context);
    }

    public TaskStackBuilder(Context context) {
        this.b = context;
    }

    public Intent editIntentAt(int i) {
        return this.a.get(i);
    }

    public TaskStackBuilder addNextIntentWithParentStack(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component != null || (component = intent.resolveActivity(this.b.getPackageManager())) != null) {
            LIZ(component);
        }
        this.a.add(intent);
        return this;
    }

    public final void LIZ(ComponentName componentName) {
        int size = this.a.size();
        try {
            Intent intentLIZIZ = C0H7H.LIZIZ(componentName, this.b);
            while (intentLIZIZ != null) {
                this.a.add(size, intentLIZIZ);
                intentLIZIZ = C0H7H.LIZIZ(intentLIZIZ.getComponent(), this.b);
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public PendingIntent getPendingIntent(int i, int i2) {
        if (!this.a.isEmpty()) {
            Intent[] intentArr = (Intent[]) this.a.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            return C459750Hti.LIZ(this.b, i, intentArr, i2, null);
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
    }
}
