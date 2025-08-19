package com.bytedance.android.ec.yata.common.perf;

/* loaded from: classes53.dex */
public final class YataPerfNode {
    public static final YataPerfNode LIZJ = new YataPerfNode("yata_ins_init_timing", "【标准-初始化SDK】");
    public static final YataPerfNode LIZLLL = new YataPerfNode("yata_adjust_fields_timing", "【标准-adjust更新，包含修改和提交到store】");
    public static final YataPerfNode LJ = new YataPerfNode("yata_adjust_modify_timing", "【遗留-adjust match和修改】");
    public static final YataPerfNode LJFF = new YataPerfNode("yata_adjust_store_dispatch_timing", "【遗留-adjust的修改提交到store】");
    public static final YataPerfNode LJI = new YataPerfNode("yata_update_build_protocol_timing", "【标准-Update网络请求构建上行数据】");
    public static final YataPerfNode LJII = new YataPerfNode("yata_update_compose_yata_param", "【非标准-Update网络请求组装yata_param】");
    public static final YataPerfNode LJIIIIZZ = new YataPerfNode("yata_update_serialize_yata_param", "【非标准-Update网络请求序列化yata_param】");
    public static final YataPerfNode LJIIIZ = new YataPerfNode("yata_update_gzip_yata_param", "【非标准-Update网络请求压缩yata_param】");
    public static final YataPerfNode LJIIJ = new YataPerfNode("yata_update_net_timing", "【标准-Update端到端网络请求】");
    public static final YataPerfNode LJIIJJI = new YataPerfNode("yata_downlink_model_timing", "【标准-Update请求结果序列化】");
    public static final YataPerfNode LJIIL = new YataPerfNode("yata_store_tree_build_timing", "【标准-区块节点树全量构建】");
    public static final YataPerfNode LJIILIIL = new YataPerfNode("yata_store_tree_update_timing", "【标准-区块节点树差量更新】");
    public static final YataPerfNode LJIILJJIL = new YataPerfNode("yata_patch_timing", "【标准-Patch执行】");
    public static final YataPerfNode LJIILL = new YataPerfNode("yata_view_upscreen_timing", "【标准-上屏】");
    public final String LIZ;
    public final String LIZIZ;

    public YataPerfNode(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
