package X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.playerkit.model.PlayerConfig;

/* renamed from: X.13Qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC20049613Qd extends InterfaceC788800UqB {
    boolean LJJIIJZLJL();

    IPlayer.IPlayerListener LJJJ();

    PlayerConfig LJJJJL();

    SparseArray LJJJLZIJ();

    <T> T execCommand(PlayerCommand<T> playerCommand);

    SparseIntArray getOptions();

    C13XJ getPlayer();

    String getSourceId();
}
