package X;

import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.TrackNodeParams;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.HintConfig;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dST, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055260dST implements ICmtInputManagerParam {
    public final BravoInputConfig LIZ;

    public C1055260dST(BravoInputConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
    public final void updateParam(CommentInputParam commentInputParam) {
        if (commentInputParam != null) {
            commentInputParam.LJIILL = this.LIZ.getInputAreaConfig().getContentMaxCount();
            commentInputParam.LJI.LIZ = this.LIZ.getInputAreaConfig().getNeedHint();
            HintConfig hintConfig = commentInputParam.LJI;
            String hintText = this.LIZ.getInputAreaConfig().getHintText();
            if (hintText == null) {
                hintText = "";
            }
            hintConfig.customAllHint(hintText);
            commentInputParam.LJIIIIZZ = this.LIZ.getFastEmojiConfig();
            final TrackNodeParams trackNodeParams = this.LIZ.getTrackNodeParams();
            if (trackNodeParams != null) {
                commentInputParam.LJFF.LIZ(new InterfaceC1051350dMA(trackNodeParams) { // from class: X.0dNW
                    public final TrackNodeParams a;

                    @Override // X.InterfaceC1051350dMA
                    public final ITrackContext mh() {
                        return null;
                    }

                    @Override // X.InterfaceC1051350dMA
                    public final InterfaceC1051350dMA SE() {
                        return this.a.LIZIZ;
                    }

                    @Override // X.InterfaceC1051350dMA
                    public final InterfaceC1051350dMA referrerTrackNode() {
                        return this.a.LIZJ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(trackNodeParams, "trackNodeParams");
                        this.a = trackNodeParams;
                    }

                    @Override // X.InterfaceC1051350dMA
                    public final void nh(C03B7 params, String eventName) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        this.a.LIZ.invoke(params, eventName);
                    }
                });
            }
            InputContent defaultInputContent = this.LIZ.getInputAreaConfig().getDefaultInputContent();
            if (defaultInputContent != null) {
                commentInputParam.setDefaultInputContent(defaultInputContent);
            }
            commentInputParam.LJII = this.LIZ.getDisableCommentStrategy();
            BravoInputConfig bravoInputConfig = this.LIZ;
            commentInputParam.LJIIJ = bravoInputConfig;
            commentInputParam.LJIILIIL = bravoInputConfig.getCompatConfig().getNeedNotifyPublishComment();
            commentInputParam.setCustomKeyBoardTag(this.LIZ.getCompatConfig().getCustomKeyBoardTag());
            commentInputParam.LJIJ = this.LIZ.getShowInDialog();
        }
    }
}
