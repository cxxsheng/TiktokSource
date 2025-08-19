package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.core.widget.GradientEditText;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.chatroom.replay.input.ReplayEmojiInputDialogFragment;
import com.bytedance.android.livesdk.interactivity.api.IExpressionService;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rDE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583970rDE implements InterfaceC1899607Pj, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1899607Pj
    public final boolean LIZLLL(CharSequence charSequence) {
        return ((ArrayList) C1585130rF6.LJ(charSequence)).isEmpty();
    }

    @Override // X.InterfaceC1899607Pj
    public final Drawable getRealDrawable(String str) {
        return ((IMiddleWareHostEmoji) ServiceManager.LJIIJ(IHostEmoji.class)).getRealDrawable(str);
    }

    @Override // X.InterfaceC1899607Pj
    public final CharSequence LIZIZ(CharSequence charSequence, float f) {
        return C1585130rF6.LJI(charSequence, f);
    }

    @Override // X.InterfaceC1899607Pj
    public final GradientEditText LIZ(int i, Context context) {
        return ((IExpressionService) ServiceManager.LJIIJ(IExpressionService.class)).createEmojiEditText(context, i);
    }

    @Override // X.InterfaceC1899607Pj
    public final int LJFF(int i, String str, boolean z) {
        int i2;
        List<C1585140rF7> listLIZIZ = C1585110rF4.LIZ().LIZIZ.LIZIZ(str);
        Intrinsics.checkNotNullExpressionValue(listLIZIZ, "getEmojiIndexList(...)");
        if (z) {
            i = 15;
        }
        Iterator it = ((ArrayList) listLIZIZ).iterator();
        while (it.hasNext()) {
            C1585140rF7 c1585140rF7 = (C1585140rF7) it.next();
            if (c1585140rF7.LIZJ > i && i >= (i2 = c1585140rF7.LIZIZ)) {
                return i2;
            }
        }
        return i;
    }

    @Override // X.InterfaceC1899607Pj
    public final View LJII(FragmentActivity fragmentActivity, boolean z, int i, final InterfaceC1899707Pk interfaceC1899707Pk) {
        return ((IExpressionService) ServiceManager.LJIIJ(IExpressionService.class)).createEmojiSelectPanel(fragmentActivity, z, i, new InterfaceC1584070rDO() { // from class: X.07Pi
            @Override // X.InterfaceC1584070rDO
            public final void LIZ() {
                InterfaceC1899707Pk interfaceC1899707Pk2 = interfaceC1899707Pk;
                if (interfaceC1899707Pk2 != null) {
                    ((C1899407Ph) interfaceC1899707Pk2).LIZ.mMessageEditView.dispatchKeyEvent(new KeyEvent(0, 67));
                }
            }

            @Override // X.InterfaceC1584070rDO
            public final void LIZIZ(BaseEmoji baseEmoji) {
                int i2;
                String string;
                InterfaceC1899707Pk interfaceC1899707Pk2 = interfaceC1899707Pk;
                if (interfaceC1899707Pk2 != null) {
                    C1899407Ph c1899407Ph = (C1899407Ph) interfaceC1899707Pk2;
                    c1899407Ph.LIZ.mMessageEditView.getText().length();
                    ReplayEmojiInputDialogFragment replayEmojiInputDialogFragment = c1899407Ph.LIZ;
                    int i3 = replayEmojiInputDialogFragment.mCurSizeAsEmojiCalced + 1;
                    boolean z2 = replayEmojiInputDialogFragment.mIsDanmuOpen;
                    if (z2) {
                        i2 = 15;
                    } else {
                        i2 = replayEmojiInputDialogFragment.mMaxInputLength;
                    }
                    if (i3 > i2) {
                        if (z2) {
                            string = replayEmojiInputDialogFragment.getString(R.string.__res_0x7f11adb2);
                        } else {
                            string = replayEmojiInputDialogFragment.getString(R.string.__res_0x7f11adb0, Integer.valueOf(replayEmojiInputDialogFragment.mMaxInputLength));
                        }
                        C1741306l6.LIZIZ(string, 1);
                        return;
                    }
                    if (TextUtils.isEmpty(baseEmoji.getDescription())) {
                        return;
                    }
                    c1899407Ph.LIZ.mMessageEditView.getText().insert(c1899407Ph.LIZ.mMessageEditView.getSelectionStart(), AnonymousClass0701.LJ().LIZIZ(baseEmoji.getDescription(), c1899407Ph.LIZ.textEmojiSizeInPx));
                }
            }
        });
    }

    @Override // X.InterfaceC1899607Pj
    public final View LIZJ(Context context, boolean z, int i, C032D param, final InterfaceC1584000rDH interfaceC1584000rDH) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (context == null) {
            return null;
        }
        IExpressionService iExpressionService = (IExpressionService) ServiceManager.LJIIJ(IExpressionService.class);
        C1583960rDD c1583960rDD = new C1583960rDD();
        c1583960rDD.LIZJ = true;
        c1583960rDD.LIZIZ = true;
        c1583960rDD.LIZLLL = true;
        c1583960rDD.LJ = param.LIZ;
        c1583960rDD.LJFF = param.LIZIZ;
        c1583960rDD.LIZ = false;
        return iExpressionService.createNewEmojiSelectPanel(context, z, i, c1583960rDD, new InterfaceC1581650r9U() { // from class: X.0rDG
            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LIZLLL(IActivityEmoji iActivityEmoji) {
            }

            @Override // X.InterfaceC1581650r9U
            public final Object LJ() {
                return null;
            }

            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LJFF(FusionEmoji fusionEmoji) {
            }

            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LJI(String str) {
            }

            @Override // X.InterfaceC1581650r9U
            public final void LIZ() {
                InterfaceC1584000rDH interfaceC1584000rDH2 = interfaceC1584000rDH;
                if (interfaceC1584000rDH2 != null) {
                    interfaceC1584000rDH2.LIZ();
                }
            }

            @Override // X.InterfaceC1581650r9U
            public final void dismissDialog() {
                InterfaceC1584000rDH interfaceC1584000rDH2 = interfaceC1584000rDH;
                if (interfaceC1584000rDH2 != null) {
                    interfaceC1584000rDH2.dismissDialog();
                }
            }

            @Override // X.InterfaceC1581650r9U
            public final void sendMsg() {
                InterfaceC1584000rDH interfaceC1584000rDH2 = interfaceC1584000rDH;
                if (interfaceC1584000rDH2 != null) {
                    interfaceC1584000rDH2.sendMsg();
                }
            }

            @Override // X.InterfaceC1581650r9U
            public final void LIZIZ(BaseEmoji baseEmoji, String str) {
                InterfaceC1584000rDH interfaceC1584000rDH2 = interfaceC1584000rDH;
                if (interfaceC1584000rDH2 != null) {
                    interfaceC1584000rDH2.LIZIZ(baseEmoji);
                }
            }

            @Override // X.InterfaceC1581650r9U
            public final void LIZJ(String str, String str2) {
                InterfaceC1584000rDH interfaceC1584000rDH2 = interfaceC1584000rDH;
                if (interfaceC1584000rDH2 != null) {
                    interfaceC1584000rDH2.LIZJ(str, str2);
                }
            }
        });
    }
}
