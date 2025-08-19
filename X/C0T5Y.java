package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTextMobData;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.TextInteractionStickerStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0T5Y, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T5Y {
    public static final String LJFF(MainBusinessContext mainBusinessContext) {
        String hashtagName;
        String hashtagName2;
        String hashtagName3;
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(mainBusinessContext, 13, InteractTrackPage.TRACK_PAGE_EDIT);
        boolean z = true;
        if (listLJIIJJI == null) {
            hashtagName = "";
        } else {
            Iterator<T> it = listLJIIJJI.iterator();
            z = true;
            hashtagName = "";
            while (it.hasNext()) {
                List<TextInteractionStickerStruct> textInteraction = ((InteractStickerStruct) it.next()).getTextInteraction();
                if (textInteraction != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : textInteraction) {
                        if (((TextInteractionStickerStruct) obj).type == 2) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        TextInteractionStickerStruct textInteractionStickerStruct = (TextInteractionStickerStruct) it2.next();
                        if (z) {
                            HashtagStruct hashtagStruct = textInteractionStickerStruct.hashtagInfo;
                            if (hashtagStruct != null && (hashtagName = hashtagStruct.getHashtagName()) != null) {
                                z = false;
                            } else {
                                z = false;
                                hashtagName = "";
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(hashtagName);
                            sb.append(',');
                            HashtagStruct hashtagStruct2 = textInteractionStickerStruct.hashtagInfo;
                            if (hashtagStruct2 == null || (hashtagName3 = hashtagStruct2.getHashtagName()) == null) {
                                hashtagName3 = "";
                            }
                            sb.append(hashtagName3);
                            hashtagName = StringBuilderCache.release(sb);
                        }
                    }
                }
            }
        }
        List<InteractStickerStruct> listLJIIJJI2 = C0TMS.LJIIJJI(mainBusinessContext, 9, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI2 != null) {
            for (InteractStickerStruct interactStickerStruct : listLJIIJJI2) {
                if (z) {
                    HashtagStruct hashtagInfo = interactStickerStruct.getHashtagInfo();
                    if (hashtagInfo != null && (hashtagName = hashtagInfo.getHashtagName()) != null) {
                        z = false;
                    } else {
                        z = false;
                        hashtagName = "";
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(hashtagName);
                    sb2.append(',');
                    HashtagStruct hashtagInfo2 = interactStickerStruct.getHashtagInfo();
                    if (hashtagInfo2 == null || (hashtagName2 = hashtagInfo2.getHashtagName()) == null) {
                        hashtagName2 = "";
                    }
                    sb2.append(hashtagName2);
                    hashtagName = StringBuilderCache.release(sb2);
                }
            }
        }
        return hashtagName;
    }

    public static final int LIZ(MainBusinessContext mainBusinessContext, int i) {
        int size;
        int i2;
        InteractTrackPage interactTrackPage = InteractTrackPage.TRACK_PAGE_EDIT;
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(mainBusinessContext, 9, interactTrackPage);
        int i3 = 0;
        if (listLJIIJJI == null) {
            size = 0;
        } else {
            size = listLJIIJJI.size();
        }
        List<InteractStickerStruct> listLJIIJJI2 = C0TMS.LJIIJJI(mainBusinessContext, 13, interactTrackPage);
        if (listLJIIJJI2 != null) {
            Iterator<T> it = listLJIIJJI2.iterator();
            i3 = 0;
            while (it.hasNext()) {
                List<TextInteractionStickerStruct> textInteraction = ((InteractStickerStruct) it.next()).getTextInteraction();
                if (textInteraction == null || ((textInteraction instanceof Collection) && textInteraction.isEmpty())) {
                    i2 = 0;
                } else {
                    Iterator<T> it2 = textInteraction.iterator();
                    i2 = 0;
                    while (it2.hasNext()) {
                        if (((TextInteractionStickerStruct) it2.next()).type == 2 && (i2 = i2 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i3 += i2;
            }
        }
        return size + i3 + i;
    }

    public static final int LIZLLL(MainBusinessContext mainBusinessContext, int i) {
        int size;
        int i2;
        InteractTrackPage interactTrackPage = InteractTrackPage.TRACK_PAGE_EDIT;
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(mainBusinessContext, 8, interactTrackPage);
        int i3 = 0;
        if (listLJIIJJI == null) {
            size = 0;
        } else {
            size = listLJIIJJI.size();
        }
        List<InteractStickerStruct> listLJIIJJI2 = C0TMS.LJIIJJI(mainBusinessContext, 13, interactTrackPage);
        if (listLJIIJJI2 != null) {
            Iterator<T> it = listLJIIJJI2.iterator();
            i3 = 0;
            while (it.hasNext()) {
                List<TextInteractionStickerStruct> textInteraction = ((InteractStickerStruct) it.next()).getTextInteraction();
                if (textInteraction == null || ((textInteraction instanceof Collection) && textInteraction.isEmpty())) {
                    i2 = 0;
                } else {
                    Iterator<T> it2 = textInteraction.iterator();
                    i2 = 0;
                    while (it2.hasNext()) {
                        if (((TextInteractionStickerStruct) it2.next()).type == 1 && (i2 = i2 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i3 += i2;
            }
        }
        return size + i3 + i;
    }

    public static final String LIZJ(InfoStickerModel infoStickerModel, MainBusinessContext mainBusinessContext, int i) {
        List<StickerItemModel> list;
        Object objFromJson;
        List<TextExtraStruct> textExtraList;
        StringBuilder sb;
        String str;
        boolean z;
        boolean z2 = true;
        String string = "";
        if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
            Iterator<T> it = list.iterator();
            z2 = true;
            while (it.hasNext()) {
                try {
                    objFromJson = CreativeNetworkFactory.LIZLLL().fromJson(((StickerItemModel) it.next()).extra, InteractTextMobData.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.int64", "gmenself", "java/lang/Exception", ProfileManager.VERSION);
                    objFromJson = null;
                }
                InteractTextMobData interactTextMobData = (InteractTextMobData) objFromJson;
                if (interactTextMobData != null && (textExtraList = interactTextMobData.getTextExtraList()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : textExtraList) {
                        if (((TextExtraStruct) obj).getType() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        it2.next();
                        if (z2) {
                            if (interactTextMobData.isAutoAdd()) {
                                string = "auto";
                            } else {
                                string = "text_entrance";
                            }
                            z2 = false;
                        } else {
                            if (interactTextMobData.isAutoAdd()) {
                                sb = new StringBuilder();
                                sb.append(string);
                                str = ",auto";
                            } else {
                                sb = new StringBuilder();
                                sb.append(string);
                                str = ",text_entrance";
                            }
                            sb.append(str);
                            string = sb.toString();
                        }
                    }
                }
            }
        }
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(mainBusinessContext, 8, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI != null) {
            Iterator<T> it3 = listLJIIJJI.iterator();
            while (it3.hasNext()) {
                it3.next();
                if (z2) {
                    string = "prop_entrance";
                    z2 = false;
                } else {
                    string = string + ",prop_entrance";
                }
            }
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (z2) {
                string = MiPushMessage.KEY_TITLE;
                z2 = false;
            } else {
                string = string + ",title";
            }
        }
        return string;
    }

    public static final String LJI(InfoStickerModel infoStickerModel, MainBusinessContext mainBusinessContext, int i) {
        List<StickerItemModel> list;
        Object objFromJson;
        List<TextExtraStruct> textExtraList;
        StringBuilder sb;
        String str;
        boolean z;
        boolean z2 = true;
        String string = "";
        if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
            Iterator<T> it = list.iterator();
            boolean z3 = true;
            while (it.hasNext()) {
                try {
                    objFromJson = CreativeNetworkFactory.LIZLLL().fromJson(((StickerItemModel) it.next()).extra, InteractTextMobData.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.int64", "gtagself", "java/lang/Exception", ProfileManager.VERSION);
                    objFromJson = null;
                }
                InteractTextMobData interactTextMobData = (InteractTextMobData) objFromJson;
                if (interactTextMobData != null && (textExtraList = interactTextMobData.getTextExtraList()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : textExtraList) {
                        if (((TextExtraStruct) obj).getType() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        it2.next();
                        if (z3) {
                            if (interactTextMobData.isAutoAdd()) {
                                string = "auto";
                            } else {
                                string = "text_entrance";
                            }
                            z3 = false;
                        } else {
                            if (interactTextMobData.isAutoAdd()) {
                                sb = new StringBuilder();
                                sb.append(string);
                                str = ",auto";
                            } else {
                                sb = new StringBuilder();
                                sb.append(string);
                                str = ",text_entrance";
                            }
                            sb.append(str);
                            string = sb.toString();
                        }
                    }
                }
            }
            z2 = z3;
        }
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(mainBusinessContext, 9, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI != null) {
            Iterator<T> it3 = listLJIIJJI.iterator();
            while (it3.hasNext()) {
                it3.next();
                if (z2) {
                    string = "prop_entrance";
                    z2 = false;
                } else {
                    string = string + ",prop_entrance";
                }
            }
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (z2) {
                string = MiPushMessage.KEY_TITLE;
                z2 = false;
            } else {
                string = string + ",title";
            }
        }
        return string;
    }
}
