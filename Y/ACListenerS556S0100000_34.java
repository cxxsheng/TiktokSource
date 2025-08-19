package Y;

import X.C1741480vJH;
import X.C1755030vf8;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.manager.EmojiManagerActivity;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuMainFragment;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel;
import java.util.ArrayList;

/* loaded from: classes29.dex */
public class ACListenerS556S0100000_34 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS556S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$1(ACListenerS556S0100000_34 aCListenerS556S0100000_34, DialogInterface dialogInterface, int i) {
        FragmentActivity activity = ((IMChatMenuMainFragment) aCListenerS556S0100000_34.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onClick$2(ACListenerS556S0100000_34 aCListenerS556S0100000_34, DialogInterface dialogInterface, int i) {
        C1755030vf8.LJJJ((C1755030vf8) aCListenerS556S0100000_34.l0);
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS556S0100000_34 aCListenerS556S0100000_34, DialogInterface dialogInterface, int i) {
        IMChatMenuViewModel iMChatMenuViewModelIV = ((IMChatMenuMainFragment) aCListenerS556S0100000_34.l0).IV();
        if (iMChatMenuViewModelIV != null) {
            iMChatMenuViewModelIV.el1();
        }
        FragmentActivity activity = ((IMChatMenuMainFragment) aCListenerS556S0100000_34.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onClick$3(ACListenerS556S0100000_34 aCListenerS556S0100000_34, DialogInterface dialogInterface, int i) {
        EmojiManagerActivity emojiManagerActivity = (EmojiManagerActivity) aCListenerS556S0100000_34.l0;
        emojiManagerActivity.getClass();
        dialogInterface.dismiss();
        EmojiBusinessMobHelper.LJIILLIIL("emoji_manage");
        emojiManagerActivity.showProgressDialog(emojiManagerActivity.getString(R.string.__res_0x7f113ea7));
        EmojiServiceProxy.get().LJIILLIIL();
        if (!C1741480vJH.LIZ.LJII((Emoji[]) ((ArrayList) emojiManagerActivity.a.LLLLLIL()).toArray(new Emoji[0]))) {
            emojiManagerActivity.dismissProgressDialog();
        }
    }
}
