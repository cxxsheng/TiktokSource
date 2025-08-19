package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17TJ;
import X.InterfaceC210262179t;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class InteractVoteConfigSerialImpl extends SerializableObjectBase<InterfaceC210262179t> implements InterfaceC210262179t, C07WH {
    public final long inviteTimer;
    public final String voteEndEvenAnimUrl;
    public final String voteEndLoseAnimUrl;
    public final String voteEndWinAnimUrl;
    public final String voteStartAnimUrl;

    @Override // X.InterfaceC210262179t
    public long getInviteTimer() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210262179t.LJLLILLLL.getClass();
        return ((Long) dataNode.get(C17TJ.LIZIZ, 30L)).longValue();
    }

    public String getVoteEndEvenAnimUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_interact_vote_end_even_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210262179t.LJLLILLLL.getClass();
        return (String) dataNode.get(C17TJ.LJFF, strRelease);
    }

    public String getVoteEndLoseAnimUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_interact_vote_end_lose_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210262179t.LJLLILLLL.getClass();
        return (String) dataNode.get(C17TJ.LJ, strRelease);
    }

    public String getVoteEndWinAnimUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_interact_vote_end_win_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210262179t.LJLLILLLL.getClass();
        return (String) dataNode.get(C17TJ.LIZLLL, strRelease);
    }

    public String getVoteStartAnimUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_interact_vote_anim_start.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210262179t.LJLLILLLL.getClass();
        return (String) dataNode.get(C17TJ.LIZJ, strRelease);
    }
}
