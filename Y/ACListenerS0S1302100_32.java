package Y;

import X.C1610840ruZ;
import X.C2536909q8;
import android.view.View;
import com.bytedance.android.live.base.model.user.User;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class ACListenerS0S1302100_32 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public int i5;
    public long j6;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S1302100_32 aCListenerS0S1302100_32, View view) throws JSONException {
        C1610840ruZ c1610840ruZ = (C1610840ruZ) aCListenerS0S1302100_32.l1;
        String str = aCListenerS0S1302100_32.s0;
        User user = (User) aCListenerS0S1302100_32.l2;
        long j = aCListenerS0S1302100_32.j6;
        int i = aCListenerS0S1302100_32.i4;
        int i2 = aCListenerS0S1302100_32.i5;
        C2536909q8 c2536909q8 = (C2536909q8) aCListenerS0S1302100_32.l3;
        c1610840ruZ.Lg(i, i2, j, user, str);
        c1610840ruZ.Jg(c2536909q8, "click");
    }

    public static final void onClick$1(ACListenerS0S1302100_32 aCListenerS0S1302100_32, View view) throws JSONException {
        C1610840ruZ c1610840ruZ = (C1610840ruZ) aCListenerS0S1302100_32.l1;
        String str = aCListenerS0S1302100_32.s0;
        User user = (User) aCListenerS0S1302100_32.l2;
        long j = aCListenerS0S1302100_32.j6;
        int i = aCListenerS0S1302100_32.i4;
        int i2 = aCListenerS0S1302100_32.i5;
        C2536909q8 c2536909q8 = (C2536909q8) aCListenerS0S1302100_32.l3;
        c1610840ruZ.Lg(i, i2, j, user, str);
        c1610840ruZ.Jg(c2536909q8, "click");
    }

    public ACListenerS0S1302100_32(C1610840ruZ c1610840ruZ, String str, User user, long j, int i, int i2, C2536909q8 c2536909q8, int i3) {
        this.$t = i3;
        this.l1 = c1610840ruZ;
        this.s0 = str;
        this.l2 = user;
        this.j6 = j;
        this.i4 = i;
        this.i5 = i2;
        this.l3 = c2536909q8;
    }
}
