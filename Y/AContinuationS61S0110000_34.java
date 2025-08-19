package Y;

import X.C1740710vI2;
import X.C1741110vIg;
import X.C1741750vJi;
import X.C1742540vKz;
import X.C1742560vL1;
import X.C1742970vLg;
import X.C1744910vOo;
import X.C1745020vOz;
import X.C527190KfC;
import X.C558610Lom;
import X.C558620Lon;
import X.InterfaceC558330LoK;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataOperationHelper;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourceCreatorListResponse;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AContinuationS61S0110000_34 implements Continuation {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // bolts.Continuation
    public final Object then(Task<Object> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            default:
                return null;
        }
    }

    public AContinuationS61S0110000_34(Map map, int i) {
        this.$t = i;
        this.l0 = map;
        this.z1 = true;
    }

    public static final Object then$0(AContinuationS61S0110000_34 aContinuationS61S0110000_34, Task task) {
        if (!aContinuationS61S0110000_34.z1) {
            ((C1741110vIg) aContinuationS61S0110000_34.l0).LJIIIIZZ();
        }
        ((C1741110vIg) aContinuationS61S0110000_34.l0).LJI = false;
        return null;
    }

    public static final Object then$1(AContinuationS61S0110000_34 aContinuationS61S0110000_34, Task task) {
        Map map;
        Intrinsics.checkNotNullParameter(task, "task");
        C1741750vJi c1741750vJi = (C1741750vJi) task.getResult();
        if (c1741750vJi == null) {
            c1741750vJi = new C1741750vJi();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addEmoji result = ");
        sb.append(c1741750vJi.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        Emoji emoji = c1741750vJi.LJFF;
        if (emoji != null && (map = (Map) aContinuationS61S0110000_34.l0) != null) {
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            map.put("emoji_type", EmojiBusinessMobHelper.LJFF(emoji.getEmojiType(), null, Integer.valueOf(emoji.getStickerType())));
        }
        SelfEmojiDataOperationHelper.LIZIZ(c1741750vJi, "", aContinuationS61S0110000_34.z1, (Map) aContinuationS61S0110000_34.l0);
        return null;
    }

    public static final Object then$3(AContinuationS61S0110000_34 aContinuationS61S0110000_34, Task task) {
        String str;
        BaseResponse baseResponse;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.getError() == null && (baseResponse = (BaseResponse) task.getResult()) != null && baseResponse.status_code == 0) {
            ((C1742560vL1) aContinuationS61S0110000_34.l0).dl1((ResourcesListAggregationResponse) task.getResult(), aContinuationS61S0110000_34.z1);
        } else {
            Throwable error = task.getError();
            if (error == null) {
                BaseResponse baseResponse2 = (BaseResponse) task.getResult();
                if (baseResponse2 != null) {
                    str = baseResponse2.status_msg;
                } else {
                    str = null;
                }
                error = new Throwable(str);
            }
            if (aContinuationS61S0110000_34.z1) {
                ((C1742560vL1) aContinuationS61S0110000_34.l0).Zk1().LIZIZ(error);
            } else {
                ((C1742560vL1) aContinuationS61S0110000_34.l0).al1().LIZIZ(error);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS61S0110000_34 aContinuationS61S0110000_34, Task task) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(task, "task");
        C1744910vOo c1744910vOo = (C1744910vOo) task.getResult();
        if (c1744910vOo != null && !TextUtils.isEmpty(c1744910vOo.LIZ)) {
            String str = c1744910vOo.LIZ;
            Intrinsics.checkNotNull(str);
            C527190KfC.LIZLLL(str, (InterfaceC558330LoK) aContinuationS61S0110000_34.l0);
            return null;
        }
        Intrinsics.checkNotNull(c1744910vOo);
        if (!TextUtils.isEmpty(c1744910vOo.LIZIZ) && aContinuationS61S0110000_34.z1) {
            C1745020vOz.LIZJ(C1740710vI2.LIZJ(), c1744910vOo.LIZIZ, 12);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadImageAsync continue error,result=");
        sb.append(c1744910vOo);
        IMLog.e("EmojiUploadHelperV2", StringBuilderCache.release(sb));
        InterfaceC558330LoK interfaceC558330LoK = (InterfaceC558330LoK) aContinuationS61S0110000_34.l0;
        if (interfaceC558330LoK == null) {
            return null;
        }
        C558610Lom c558610Lom = new C558610Lom(2);
        Long l = c1744910vOo.LIZJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -4;
        }
        c558610Lom.LIZ(jLongValue);
        String str2 = c1744910vOo.LIZIZ;
        C558620Lon c558620Lon = c558610Lom.LIZ;
        c558620Lon.LIZJ = str2;
        c558620Lon.LIZLLL = "uploadImageAsync5";
        interfaceC558330LoK.LIZJ(c558620Lon);
        return null;
    }

    public static final Object then$2(AContinuationS61S0110000_34 aContinuationS61S0110000_34, Task task) {
        String str;
        BaseResponse baseResponse;
        List<Resources> resourcesList;
        List<Resources> value;
        List<Resources> value2;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isCompleted()) {
            if (task.getError() == null && (baseResponse = (BaseResponse) task.getResult()) != null && baseResponse.status_code == 0) {
                ResourceCreatorListResponse resourceCreatorListResponse = (ResourceCreatorListResponse) task.getResult();
                if (resourceCreatorListResponse != null) {
                    Long nextCursor = resourceCreatorListResponse.getNextCursor();
                    if (nextCursor != null) {
                        ((C1742540vKz) aContinuationS61S0110000_34.l0).f = nextCursor.longValue();
                    }
                    Boolean hasMore = resourceCreatorListResponse.getHasMore();
                    if (hasMore != null) {
                        ((C1742540vKz) aContinuationS61S0110000_34.l0).e = hasMore.booleanValue();
                    }
                }
                if (!aContinuationS61S0110000_34.z1 && (value2 = ((C1742540vKz) aContinuationS61S0110000_34.l0).Yk1().getValue()) != null) {
                    value2.clear();
                }
                if (resourceCreatorListResponse != null && (resourcesList = resourceCreatorListResponse.getResourcesList()) != null && (value = ((C1742540vKz) aContinuationS61S0110000_34.l0).Yk1().getValue()) != null) {
                    value.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) resourcesList));
                }
                if (aContinuationS61S0110000_34.z1) {
                    C1742970vLg<Resources> c1742970vLgZk1 = ((C1742540vKz) aContinuationS61S0110000_34.l0).Zk1();
                    C1742540vKz c1742540vKz = (C1742540vKz) aContinuationS61S0110000_34.l0;
                    c1742970vLgZk1.LIZJ = c1742540vKz.e;
                    c1742540vKz.Zk1().LIZLLL();
                } else {
                    C1742970vLg<Resources> c1742970vLgAl1 = ((C1742540vKz) aContinuationS61S0110000_34.l0).al1();
                    C1742540vKz c1742540vKz2 = (C1742540vKz) aContinuationS61S0110000_34.l0;
                    c1742970vLgAl1.LIZJ = c1742540vKz2.e;
                    c1742540vKz2.al1().LIZLLL();
                }
            } else {
                Throwable error = task.getError();
                if (error == null) {
                    BaseResponse baseResponse2 = (BaseResponse) task.getResult();
                    if (baseResponse2 != null) {
                        str = baseResponse2.status_msg;
                    } else {
                        str = null;
                    }
                    error = new Throwable(str);
                }
                if (aContinuationS61S0110000_34.z1) {
                    ((C1742540vKz) aContinuationS61S0110000_34.l0).Zk1().LIZIZ(error);
                } else {
                    ((C1742540vKz) aContinuationS61S0110000_34.l0).al1().LIZIZ(error);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS61S0110000_34(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
