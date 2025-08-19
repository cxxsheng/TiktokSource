package X;

import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishEventType;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishFinishParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773380w8j implements IPublishStateChangeEvent {
    public final MomentPublishEventType LIZ;
    public final IMomentPublishModel LIZIZ;
    public Object LIZJ;

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent
    public final Object getExt() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent
    public final IMomentPublishModel getPublishModel() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent
    public final MomentPublishEventType getType() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent
    public final MomentPublishFinishParam getFinishParam() {
        Object obj = this.LIZJ;
        if (obj instanceof MomentPublishFinishParam) {
            return (MomentPublishFinishParam) obj;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent
    public final void setExt(Object obj) {
        this.LIZJ = obj;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent
    public final void setFinishParam(Object obj) {
        this.LIZJ = obj;
    }

    public C1773380w8j(MomentPublishEventType type, IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZ = type;
        this.LIZIZ = publishModel;
    }
}
