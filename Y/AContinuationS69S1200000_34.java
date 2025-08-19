package Y;

import X.C1739920vGl;
import X.C1741500vJJ;
import X.C1741810vJo;
import X.C1743040vLn;
import X.C1743080vLr;
import X.InterfaceC1741830vJq;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.experiment.OnLineEmojiLoadOptSetting;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.OnlineSmallEmojiResManager;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmoji;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmojiResInfo;
import com.ss.android.ugc.aweme.emoji.systememoji.SystemEmojiResManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public class AContinuationS69S1200000_34 implements Continuation {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS69S1200000_34 aContinuationS69S1200000_34, Task task) {
        boolean z;
        Intrinsics.checkNotNullParameter(task, "task");
        C1741810vJo c1741810vJo = (C1741810vJo) task.getResult();
        if (c1741810vJo == null) {
            c1741810vJo = new C1741810vJo();
        }
        int i = c1741810vJo.LJI;
        ArrayList<Emoji> arrayList = c1741810vJo.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batchAddEmoji result = ");
        int i2 = c1741810vJo.LJI;
        if (i2 != 0 && i2 != 3 && i2 != 4 && i2 != 5 && i2 != 6) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (arrayList == null) {
            ((InterfaceC1741830vJq) aContinuationS69S1200000_34.l1).LJIILJJIL(i, c1741810vJo.LJ);
            ((InterfaceC1741830vJq) aContinuationS69S1200000_34.l1).LIZIZ(i, aContinuationS69S1200000_34.s0, c1741810vJo);
            C1741500vJJ c1741500vJJ = (C1741500vJJ) aContinuationS69S1200000_34.l2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("emojiList = null,errorCode:");
            sb2.append(c1741810vJo.LJ);
            c1741500vJJ.LIZIZ("self_emoji_batch_create", StringBuilderCache.release(sb2), false);
            return null;
        }
        int i3 = c1741810vJo.LJI;
        if (i3 != 0 && i3 != 3 && i3 != 4 && i3 != 5 && i3 != 6) {
            ((InterfaceC1741830vJq) aContinuationS69S1200000_34.l1).LJIILJJIL(i, c1741810vJo.LJ);
            C1741500vJJ c1741500vJJ2 = (C1741500vJJ) aContinuationS69S1200000_34.l2;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("errorCode:");
            sb3.append(c1741810vJo.LJ);
            c1741500vJJ2.LIZIZ("self_emoji_batch_create", StringBuilderCache.release(sb3), false);
        } else {
            ((InterfaceC1741830vJq) aContinuationS69S1200000_34.l1).LIZ(i, arrayList);
            ((C1741500vJJ) aContinuationS69S1200000_34.l2).LIZIZ("self_emoji_batch_create", null, true);
        }
        ((InterfaceC1741830vJq) aContinuationS69S1200000_34.l1).LIZIZ(i, aContinuationS69S1200000_34.s0, c1741810vJo);
        return null;
    }

    public static final Object then$1(AContinuationS69S1200000_34 aContinuationS69S1200000_34, Task task) throws Exception {
        boolean z;
        String message;
        ((C1741500vJJ) aContinuationS69S1200000_34.l1).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnlineEmojiResManager preloadResourceInfo: ");
        sb.append(aContinuationS69S1200000_34.s0);
        sb.append(", result=");
        sb.append(task.getResult());
        IMLog.i(StringBuilderCache.release(sb));
        OnlineSmallEmojiResInfo onlineSmallEmojiResInfo = (OnlineSmallEmojiResInfo) task.getResult();
        if (onlineSmallEmojiResInfo != null && onlineSmallEmojiResInfo.isValid()) {
            OnlineSmallEmojiResManager onlineSmallEmojiResManager = (OnlineSmallEmojiResManager) aContinuationS69S1200000_34.l2;
            String str = aContinuationS69S1200000_34.s0;
            try {
                onlineSmallEmojiResManager.getClass();
                onlineSmallEmojiResManager.LIZ = OnlineSmallEmojiResManager.LJ(onlineSmallEmojiResInfo);
                synchronized (onlineSmallEmojiResManager) {
                    List<OnlineSmallEmoji> stickers = onlineSmallEmojiResInfo.getStickers();
                    Intrinsics.checkNotNull(stickers);
                    for (OnlineSmallEmoji onlineSmallEmoji : stickers) {
                        if (onlineSmallEmoji.isDouyinEmoji()) {
                            ((LinkedHashMap) onlineSmallEmojiResManager.LIZIZ.getValue()).put(onlineSmallEmoji.getDisplayName(), onlineSmallEmoji.getUri());
                            if (((Boolean) onlineSmallEmojiResManager.LJIIL.getValue()).booleanValue()) {
                                ((LinkedHashMap) onlineSmallEmojiResManager.LIZJ.getValue()).put(onlineSmallEmoji.getDisplayName(), onlineSmallEmoji.getShowName());
                            }
                        } else if (onlineSmallEmojiResManager.LJFF()) {
                            SystemEmojiResManager.LJ.LIZ().put(onlineSmallEmoji.getDisplayName(), onlineSmallEmoji.getUri());
                        }
                        if (onlineSmallEmoji.showInPanel()) {
                            onlineSmallEmojiResManager.LJI().put(onlineSmallEmoji.getDisplayName(), onlineSmallEmoji.getUri());
                            ((LinkedHashMap) onlineSmallEmojiResManager.LJFF.getValue()).put(onlineSmallEmoji.getDisplayName(), onlineSmallEmoji.getShowName());
                            onlineSmallEmojiResManager.LIZLLL.put(StringsKt__StringsKt.substringBefore$default(onlineSmallEmoji.getUri(), ".png", (String) null, 2, (Object) null), onlineSmallEmoji.getDisplayName());
                        }
                    }
                }
                C1743080vLr cacheInfo = OnlineSmallEmojiResManager.LJ(onlineSmallEmojiResInfo);
                Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
                C1743040vLn c1743040vLn = new C1743040vLn(cacheInfo);
                HadesEmojiResManager.LJFF(onlineSmallEmojiResInfo);
                onlineSmallEmojiResManager.LJI = c1743040vLn;
                onlineSmallEmojiResManager.LJIILJJIL(2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("OnlineEmojiResManager preloadResourceInfo success, preloadState=");
                sb2.append(onlineSmallEmojiResManager.LJIIIZ);
                IMLog.i(StringBuilderCache.release(sb2));
                C1739920vGl.LIZ().LIZ.edit().putString("key_loaded_system_small_emoji_md5", str).apply();
                if (onlineSmallEmojiResManager.LJFF()) {
                    SystemEmojiResManager.LJ.LIZIZ(onlineSmallEmojiResInfo);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sma3.onl.OnlineSmallEmojiResManager$loadResourceInfo$2", "the2", "java/lang/Exception", ProfileManager.VERSION);
                if (OnLineEmojiLoadOptSetting.LIZIZ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("loadResInfo Failed, md5=");
                    sb3.append(str);
                    sb3.append(", try load LastLoaded emojiResInfo! error = ");
                    sb3.append(e.getMessage());
                    IMLog.LIZJ(StringBuilderCache.release(sb3));
                    onlineSmallEmojiResManager.LIZ();
                }
                EmojiBusinessMobHelper.LJJII(Integer.valueOf(onlineSmallEmojiResManager.LJIIIZ), "runtime", "load_resource_error", null);
                throw e;
            }
        } else {
            String str2 = aContinuationS69S1200000_34.s0;
            OnlineSmallEmojiResManager onlineSmallEmojiResManager2 = (OnlineSmallEmojiResManager) aContinuationS69S1200000_34.l2;
            if (OnLineEmojiLoadOptSetting.LIZIZ) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("loadResInfo Failed, md5=");
                sb4.append(str2);
                sb4.append(", try load LastLoaded emojiResInfo!");
                IMLog.i(StringBuilderCache.release(sb4));
                onlineSmallEmojiResManager2.LIZ();
            }
            onlineSmallEmojiResManager2.LJIILJJIL(3);
            EmojiBusinessMobHelper.LJJII(Integer.valueOf(onlineSmallEmojiResManager2.LJIIIZ), "runtime", "load_resource_failed", null);
        }
        C1741500vJJ c1741500vJJ = (C1741500vJJ) aContinuationS69S1200000_34.l1;
        if (((OnlineSmallEmojiResManager) aContinuationS69S1200000_34.l2).LJIIIZ == 2) {
            z = true;
        } else {
            z = false;
        }
        Exception error = task.getError();
        if (error != null) {
            message = error.getMessage();
        } else {
            message = null;
        }
        c1741500vJJ.LIZIZ("small_emoji_disk_fetch", message, z);
        return null;
    }

    public static final Object then$2(AContinuationS69S1200000_34 aContinuationS69S1200000_34, Task task) throws Exception {
        boolean z;
        String message;
        ((C1741500vJJ) aContinuationS69S1200000_34.l1).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnlineEmojiResManager loadResourceInfo: ");
        sb.append(aContinuationS69S1200000_34.s0);
        sb.append(", result=");
        sb.append(task.getResult());
        IMLog.LIZ(StringBuilderCache.release(sb));
        OnlineSmallEmojiResInfo onlineSmallEmojiResInfo = (OnlineSmallEmojiResInfo) task.getResult();
        if (onlineSmallEmojiResInfo != null && onlineSmallEmojiResInfo.isValid()) {
            OnlineSmallEmojiResManager onlineSmallEmojiResManager = (OnlineSmallEmojiResManager) aContinuationS69S1200000_34.l2;
            try {
                onlineSmallEmojiResManager.getClass();
                onlineSmallEmojiResManager.LIZ = OnlineSmallEmojiResManager.LJ(onlineSmallEmojiResInfo);
                synchronized (onlineSmallEmojiResManager) {
                    List<OnlineSmallEmoji> stickers = onlineSmallEmojiResInfo.getStickers();
                    Intrinsics.checkNotNull(stickers);
                    for (OnlineSmallEmoji onlineSmallEmoji : stickers) {
                        if (onlineSmallEmoji.isDouyinEmoji()) {
                            ((LinkedHashMap) onlineSmallEmojiResManager.LIZIZ.getValue()).put(onlineSmallEmoji.getDisplayName(), onlineSmallEmoji.getUri());
                            if (((Boolean) onlineSmallEmojiResManager.LJIIL.getValue()).booleanValue()) {
                                ((LinkedHashMap) onlineSmallEmojiResManager.LIZJ.getValue()).put(onlineSmallEmoji.getDisplayName(), onlineSmallEmoji.getShowName());
                            }
                        } else if (onlineSmallEmojiResManager.LJFF()) {
                            SystemEmojiResManager.LJ.LIZ().put(onlineSmallEmoji.getDisplayName(), onlineSmallEmoji.getUri());
                        }
                        if (onlineSmallEmoji.showInPanel()) {
                            onlineSmallEmojiResManager.LJI().put(onlineSmallEmoji.getDisplayName(), onlineSmallEmoji.getUri());
                            ((LinkedHashMap) onlineSmallEmojiResManager.LJFF.getValue()).put(onlineSmallEmoji.getDisplayName(), onlineSmallEmoji.getShowName());
                            onlineSmallEmojiResManager.LIZLLL.put(StringsKt__StringsKt.substringBefore$default(onlineSmallEmoji.getUri(), ".png", (String) null, 2, (Object) null), onlineSmallEmoji.getDisplayName());
                        }
                    }
                }
                C1743080vLr cacheInfo = OnlineSmallEmojiResManager.LJ(onlineSmallEmojiResInfo);
                Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
                C1743040vLn c1743040vLn = new C1743040vLn(cacheInfo);
                HadesEmojiResManager.LJFF(onlineSmallEmojiResInfo);
                onlineSmallEmojiResManager.LJI = c1743040vLn;
                onlineSmallEmojiResManager.LJIILJJIL(2);
                EmojiBusinessMobHelper.LJJII(Integer.valueOf(onlineSmallEmojiResManager.LJIIIZ), "init", "last_md5_success", null);
                if (onlineSmallEmojiResManager.LJFF()) {
                    SystemEmojiResManager.LJ.LIZIZ(onlineSmallEmojiResInfo);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sma3.onl.OnlineSmallEmojiResManager$loadDisCacheEmojiInfo$2", "the2", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Error Happened while loading! error = ");
                sb2.append(e.getMessage());
                sb2.append(", back to LocalEmoji!");
                IMLog.LIZJ(StringBuilderCache.release(sb2));
                EmojiBusinessMobHelper.LJJII(Integer.valueOf(onlineSmallEmojiResManager.LJIIIZ), "init", "last_md5_error", null);
                throw e;
            }
        } else {
            String str = aContinuationS69S1200000_34.s0;
            OnlineSmallEmojiResManager onlineSmallEmojiResManager2 = (OnlineSmallEmojiResManager) aContinuationS69S1200000_34.l2;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("loadResInfo Failed, md5=");
            sb3.append(str);
            sb3.append(", back to LocalEmoji!");
            IMLog.i(StringBuilderCache.release(sb3));
            onlineSmallEmojiResManager2.LJIILJJIL(3);
            EmojiBusinessMobHelper.LJJII(Integer.valueOf(onlineSmallEmojiResManager2.LJIIIZ), "init", "last_md5_failed", null);
        }
        C1741500vJJ c1741500vJJ = (C1741500vJJ) aContinuationS69S1200000_34.l1;
        if (((OnlineSmallEmojiResManager) aContinuationS69S1200000_34.l2).LJIIIZ == 2) {
            z = true;
        } else {
            z = false;
        }
        Exception error = task.getError();
        if (error != null) {
            message = error.getMessage();
        } else {
            message = null;
        }
        c1741500vJJ.LIZIZ("small_emoji_disk_fetch", message, z);
        return null;
    }

    public AContinuationS69S1200000_34(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
