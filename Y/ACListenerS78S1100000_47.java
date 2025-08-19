package Y;

import android.content.DialogInterface;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;

/* loaded from: classes43.dex */
public class ACListenerS78S1100000_47 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS78S1100000_47(String str, Object obj, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }

    public static final void onClick$0(ACListenerS78S1100000_47 aCListenerS78S1100000_47, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (aCListenerS78S1100000_47.s0.equals(((DiskDeepCleanActivity) aCListenerS78S1100000_47.l1).f)) {
            ((DiskDeepCleanActivity) aCListenerS78S1100000_47.l1).u1 = false;
        } else {
            ((DiskDeepCleanActivity) aCListenerS78S1100000_47.l1).p1 = false;
        }
    }

    public static final void onClick$1(ACListenerS78S1100000_47 aCListenerS78S1100000_47, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        String str = aCListenerS78S1100000_47.s0;
        IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
        if (str.equals(BuiltinFetcher.BUILTIN_DIR)) {
            ((DiskManagerActivity) aCListenerS78S1100000_47.l1).g1 = false;
        } else {
            ((DiskManagerActivity) aCListenerS78S1100000_47.l1).b1 = false;
        }
    }
}
