package X;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.ss.android.ugc.aweme.player.sdk.api.INetClient;
import com.ss.android.ugc.aweme.player.sdk.api.ISensitiveSceneTransmitter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.13e0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20100113e0 {
    public final Context LIZ;
    public final PlayerConfig.Type LIZIZ;
    public final INetClient LIZJ;
    public final ISensitiveSceneTransmitter LIZLLL;
    public final SparseIntArray LJ;
    public final SparseArray LJFF;
    public final C20100713e6 LJI;
    public final PlayerConfig.BufferConfig LJII;
    public final List<C1757460vj3> LJIIIIZZ;
    public final List<C1757460vj3> LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final int LJIILIIL;
    public final boolean LJIILJJIL;
    public final int LJIILL;
    public final boolean LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public final boolean LJIJI;
    public final int LJIJJ;
    public final int LJIJJLI;
    public final int LJIL;
    public final boolean LJJ;
    public final int LJJI;
    public final int LJJIFFI;
    public final int LJJII;
    public final boolean LJJIII;
    public final int LJJIIJ;
    public final int LJJIIJZLJL;
    public final boolean LJJIIZ;
    public final int LJJIIZI;
    public final int LJJIJ;
    public final int LJJIJIIJI;
    public final int LJJIJIIJIL;
    public final boolean LJJIJIL;
    public final boolean LJJIJL;
    public final boolean LJJIJLIJ;
    public final boolean LJJIL;
    public final int LJJIZ;
    public final int LJJJ;
    public final int LJJJI;
    public final boolean LJJJIL;
    public final int LJJJJ;
    public final int LJJJJI;
    public final boolean LJJJJIZL;
    public final boolean LJJJJJ;
    public final int LJJJJJL;
    public final int LJJJJL;

    public final PlayerConfig LIZ() {
        return new PlayerConfig(this);
    }

    public C20100113e0(PlayerConfig playerConfig, Context context, PlayerConfig.Type type, C935030aKY c935030aKY, C20063513Vm c20063513Vm, ISensitiveSceneTransmitter iSensitiveSceneTransmitter) {
        SparseIntArray sparseIntArrayClone;
        SparseArray sparseArrayClone;
        C20100713e6 c20100713e6;
        PlayerConfig.BufferConfig bufferConfig;
        ArrayList arrayList;
        this.LIZ = context;
        this.LIZIZ = type;
        this.LIZJ = c20063513Vm;
        this.LIZLLL = iSensitiveSceneTransmitter;
        SparseIntArray sparseIntArray = playerConfig.LJFF;
        if (sparseIntArray == null) {
            sparseIntArrayClone = null;
        } else {
            sparseIntArrayClone = sparseIntArray.clone();
        }
        this.LJ = sparseIntArrayClone;
        SparseArray sparseArray = playerConfig.LJI;
        if (sparseArray == null) {
            sparseArrayClone = null;
        } else {
            sparseArrayClone = sparseArray.clone();
        }
        this.LJFF = sparseArrayClone;
        C20100713e6 c20100713e62 = playerConfig.LJII;
        if (c20100713e62 == null) {
            c20100713e6 = null;
        } else {
            c20100713e6 = new C20100713e6(new C20100813e7(c20100713e62));
        }
        this.LJI = c20100713e6;
        PlayerConfig.BufferConfig bufferConfig2 = playerConfig.LJJJJIZL;
        if (bufferConfig2 == null) {
            bufferConfig = null;
        } else {
            bufferConfig = new PlayerConfig.BufferConfig(new C20100613e5(bufferConfig2));
        }
        this.LJII = bufferConfig;
        if (playerConfig.LJJJJLL == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(playerConfig.LJJJJLL);
        }
        this.LJIIIIZZ = arrayList;
        this.LJIIIZ = playerConfig.LJJJJZ != null ? new ArrayList(playerConfig.LJJJJZ) : null;
        this.LJIIJ = playerConfig.LIZJ;
        this.LJIIJJI = playerConfig.LIZLLL;
        this.LJIIL = playerConfig.LJ;
        this.LJIILIIL = playerConfig.LJIIIIZZ;
        this.LJIILJJIL = playerConfig.LJIIIZ;
        this.LJIILL = playerConfig.LJIIJ;
        this.LJIILLIIL = playerConfig.LJIILIIL;
        this.LJIIZILJ = playerConfig.LJIILJJIL;
        this.LJIJ = playerConfig.LJIILL;
        this.LJIJI = playerConfig.LJIILLIIL;
        this.LJIJJ = playerConfig.LJIIZILJ;
        this.LJIJJLI = playerConfig.LJIJ;
        this.LJIL = playerConfig.LJIJI;
        this.LJJ = playerConfig.LJIL;
        this.LJJI = playerConfig.LJJ;
        this.LJJIFFI = playerConfig.LJJI;
        this.LJJII = playerConfig.LJJIFFI;
        this.LJJIII = playerConfig.LJJII;
        this.LJJIIJ = playerConfig.LJJIII;
        this.LJJIIJZLJL = playerConfig.LJJIIJ;
        this.LJJIIZ = playerConfig.LJJIIJZLJL;
        this.LJJIIZI = playerConfig.LJJIIZI;
        this.LJJIJ = playerConfig.LJJIJ;
        this.LJJIJIIJI = playerConfig.LJJIJIIJI;
        this.LJJIJIIJIL = playerConfig.LJJIJIIJIL;
        this.LJJIJIL = playerConfig.LJJIJIL;
        this.LJJIJL = playerConfig.LJJIJL;
        this.LJJIJLIJ = playerConfig.LJJIJLIJ;
        this.LJJIL = playerConfig.LJJIL;
        this.LJJIZ = playerConfig.LJJIZ;
        this.LJJJ = playerConfig.LJJJ;
        this.LJJJI = playerConfig.LJJJI;
        this.LJJJIL = playerConfig.LJJJIL;
        this.LJJJJ = playerConfig.LJJJJ;
        this.LJJJJI = playerConfig.LJJJJI;
        this.LJJJJIZL = playerConfig.LJJJJJ;
        this.LJJJJJ = playerConfig.LJJJJJL;
        this.LJJJJJL = playerConfig.LJJJJL;
        this.LJJJJL = playerConfig.LJJJJLI;
    }
}
