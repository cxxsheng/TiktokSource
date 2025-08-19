package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueState;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken;

/* renamed from: X.127E, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C127E implements IQueueToken {
    public final /* synthetic */ IXPlayApiForLive.IQueueToken LIZ;

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final /* synthetic */ int getRankTotal() {
        return IQueueToken.CC.$default$getRankTotal(this);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final long getActualWaitingTime() {
        return this.LIZ.getActualWaitingTime();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final long getExpireTime() {
        return this.LIZ.getExpireTime();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final String getGameId() {
        return this.LIZ.getGameId();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final Object getOriginGameTokenObject() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final long getQueueEstimatedWaitingTime() {
        return this.LIZ.getQueueEstimatedWaitingTime();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final String getQueueId() {
        return this.LIZ.getQueueId();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final int getRanking() {
        return this.LIZ.getRanking();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final String getStateInfo() {
        return this.LIZ.getStateInfo();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final String getSubChannel() {
        return this.LIZ.getSubChannel();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final int getSurpass() {
        return this.LIZ.getSurpass();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final long getWaitTime() {
        return this.LIZ.getWaitTime();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final boolean isLocalExpire() {
        return this.LIZ.isLocalExpire();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken
    public final IQueueState getState() {
        IXPlayApiForLive.IQueueState state = this.LIZ.getState();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getState  ");
        sb.append(state);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        if (state == null) {
            return IQueueState.DEFULT_ERROR;
        }
        switch (C12C8.LIZIZ[state.ordinal()]) {
        }
        return IQueueState.DEFULT_ERROR;
    }

    public C127E(IXPlayApiForLive.IQueueToken iQueueToken) {
        this.LIZ = iQueueToken;
    }
}
