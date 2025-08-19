package Y;

import X.C1FGE;
import X.C1FGI;
import X.InterfaceC537170KvI;
import X.InterfaceC734580Skv;
import android.content.DialogInterface;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.livenoticesticker.widget.stickerpanel.LiveNoticeStickerLayout;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ACListenerS568S0100000_50 implements DialogInterface.OnClickListener {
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
        }
    }

    public ACListenerS568S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$1(ACListenerS568S0100000_50 aCListenerS568S0100000_50, DialogInterface dialogInterface, int i) {
        ((LiveNoticeStickerLayout) aCListenerS568S0100000_50.l0).LJII();
    }

    public static final void onClick$0(ACListenerS568S0100000_50 aCListenerS568S0100000_50, DialogInterface dialogInterface, int i) {
        InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aCListenerS568S0100000_50.l0;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onSuccess(null);
        }
    }

    public static final void onClick$2(ACListenerS568S0100000_50 aCListenerS568S0100000_50, DialogInterface dialogInterface, int i) {
        String speakerID;
        List<C1FGE> list;
        Object next;
        C1FGI c1fgi;
        ReadTextEffectScene readTextEffectScene = (ReadTextEffectScene) aCListenerS568S0100000_50.l0;
        InterfaceC734580Skv interfaceC734580Skv = readTextEffectScene.k;
        if (interfaceC734580Skv != null && (speakerID = interfaceC734580Skv.LIZJ().getSpeakerID()) != null && NetworkUtils.isNetworkAvailable(readTextEffectScene.requireSceneContext()) && (list = readTextEffectScene.v) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1FGE) next).LIZJ.LIZ(), speakerID)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1FGE c1fge = (C1FGE) next;
            if (c1fge != null && (c1fgi = readTextEffectScene.d) != null) {
                c1fgi.U3(speakerID, CollectionsKt__CollectionsJVMKt.listOf(c1fge.LIZ.getEffectId()), new ALambdaS575S0200000_50(readTextEffectScene, c1fge, 77), new ALambdaS860S0100000_29(readTextEffectScene, 1231));
            }
        }
        dialogInterface.dismiss();
    }
}
