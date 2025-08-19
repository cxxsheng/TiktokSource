package Y;

import X.C19JY;
import X.C21558619In;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ACListenerS68S0101000_44 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS68S0101000_44(FeedPlayablePresenter feedPlayablePresenter, int i, int i2) {
        this.$t = i2;
        this.l0 = feedPlayablePresenter;
        this.i1 = i;
    }

    public static final void onClick$0(ACListenerS68S0101000_44 aCListenerS68S0101000_44, DialogInterface dialogInterface, int i) throws JSONException {
        PlayablePlugin playablePlugin;
        C19JY c19jy = ((FeedPlayablePresenter) aCListenerS68S0101000_44.l0).u;
        if (c19jy != null && (playablePlugin = c19jy.LIZJ) != null) {
            playablePlugin.permissionDialogCancel(aCListenerS68S0101000_44.i1);
        }
    }

    public static final void onClick$1(ACListenerS68S0101000_44 aCListenerS68S0101000_44, DialogInterface dialogInterface, int i) throws JSONException {
        Context context;
        Fragment fragment;
        PlayablePlugin playablePlugin;
        C19JY c19jy = ((FeedPlayablePresenter) aCListenerS68S0101000_44.l0).u;
        if (c19jy != null && (playablePlugin = c19jy.LIZJ) != null) {
            playablePlugin.permissionDialogSetting(aCListenerS68S0101000_44.i1);
        }
        C21558619In c21558619In = ((FeedPlayablePresenter) aCListenerS68S0101000_44.l0).a;
        if (c21558619In != null && (fragment = c21558619In.a) != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context);
        FactoryPermissionUtils.openSettingActivity(context);
    }
}
